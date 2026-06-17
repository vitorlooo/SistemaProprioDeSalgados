package com.sistema.coxinha.facade;

import com.sistema.coxinha.command.*;
import com.sistema.coxinha.model.*;
import com.sistema.coxinha.persistence.ClienteDAO;
import com.sistema.coxinha.strategy.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

@Component // ADICIONADO: Avisa ao Spring que esta classe deve ser gerenciada pelo sistema
public class SistemaFacade {

    @Autowired
    private ClienteDAO dao;

    @Autowired
    private PrecoPadrao precoPadrao;

    @Autowired
    private PrecoPromocional precoPromocional;

    private final SlotNotas caixa = new SlotNotas();
    private final Map<Long, CoxinhaCommand> historicoComandos = new HashMap<>();
    private long idComandoContador = 1;
    
    // Subsistema 1: Autenticação (Controla o processo de login do usuario)
    // Pega o nome digitado, usa dao para buscar no banco, se nao achar barra o acesso. Se achar, confere se a senha bate.
    public String autenticarCliente(String nome, String senha) {
        Cliente cliente = dao.findByNome(nome);
        if (cliente == null) 
        	return "{\"status\": \"erro\", \"mensagem\": \"Usuário não encontrado.\"}";
        if (!cliente.getSenha().equals(senha)) 
        	return "{\"status\": \"erro\", \"mensagem\": \"Senha incorreta.\"}";
        
        //Se tudo bater certo, monta um JSON de sucesso com ID, nome e saldo.
        return "{\"status\": \"sucesso\", \"mensagem\": \"Login efetuado com sucesso!\", " +
               "\"perfil\": {\"id\": " + cliente.getId() + ", \"nome\": \"" + cliente.getNome() + "\", \"saldo\": " + cliente.getSaldo() + "}}";
    }

    
    // Subsistema 2: Vendas (Integrando Factory, Strategy e Command)
    public String processarPedido(Long clienteId, String sabor, Double valorNota, Integer quantidade, boolean usarPromocao) {
        if (quantidade == null || quantidade <= 0) {
            return "{\"status\": \"erro\", \"mensagem\": \"A quantidade deve ser maior que zero.\"}";
        }

        try {
        	// Utilização do PATTERN: Factory
        	// Passa sabor(Frango ou Catupiry) para CoxinhaFactory que cria e devolve a classe concreta escondendo o comando new
            Coxinha coxinha = CoxinhaFactory.criarCoxinha(sabor);

        	// Utilização do PATTERN: Strategy
            CalculoPrecoStrategy estrategia = usarPromocao ? precoPromocional : precoPadrao;

            // Utilização do PATTERN: Command
            // Empacota cliente e coxinha e manda rodar .executar()
            CoxinhaCommand comando = new PedidoCommand(dao, caixa, clienteId, coxinha, valorNota, quantidade, estrategia);
            String resultadoJson = comando.executar();

            if (resultadoJson.contains("sucesso")) {
                historicoComandos.put(idComandoContador, comando);
                resultadoJson = resultadoJson.replace("}", ", \"idEstorno\": " + idComandoContador + "}");
                idComandoContador++;
            }
            return resultadoJson;

        } catch (IllegalArgumentException e) {
            return "{\"status\": \"erro\", \"mensagem\": \"" + e.getMessage() + "\"}";
        }
    }
    
    // Subsistema 3: Reversão e Cancelamentos (Command Pattern)
    // Recebe ID do pedido, vai até a lista historicoComandos, caso encontre algo aciona o método .desfazer()
    public String desfazerPedido(Long pedidoId) {
        CoxinhaCommand comando = historicoComandos.get(pedidoId);
        if (comando == null) {
            return "{\"status\": \"erro\", \"mensagem\": \"Pedido não encontrado ou já estornado.\"}";
        }

        String resultadoEstorno = comando.desfazer();
        historicoComandos.remove(pedidoId);
        return resultadoEstorno;
    }

    // Subsistema 4: Consultas (DAO Pattern)
    // Pega o ID do cliente logado e repassa para o banco, busca as linhas e retorna o histórico
    public List<Movimentacao> buscarHistoricoConsumo(Long clienteId) {
        return dao.findHistoricoByClienteId(clienteId);
    }
}
