package com.sistema.coxinha.command;

import com.sistema.coxinha.model.*;
import com.sistema.coxinha.persistence.ClienteDAO;
import com.sistema.coxinha.strategy.CalculoPrecoStrategy;
import java.time.LocalDateTime;

public class PedidoCommand implements CoxinhaCommand {

    private final ClienteDAO dao;
    private final SlotNotas caixa;
    private final Long clienteId;
    private final Coxinha coxinha;
    private final Double valorNota;
    private final Integer quantidade; 
    private final CalculoPrecoStrategy estrategia;

    private Double precoTotalCobrado; 
    private Movimentacao movimentacaoGerada;

    public PedidoCommand(ClienteDAO dao, SlotNotas caixa, Long clienteId, Coxinha coxinha, Double valorNota, Integer quantidade, CalculoPrecoStrategy estrategia) {
        this.dao = dao;
        this.caixa = caixa;
        this.clienteId = clienteId;
        this.coxinha = coxinha;
        this.valorNota = valorNota;
        this.quantidade = quantidade;
        this.estrategia = estrategia;
    }

    @Override
    public String executar() {
        Cliente cliente = dao.findById(clienteId); //Busca cliente no banco
        if (cliente == null) 
        	return "{\"status\": \"erro\", \"mensagem\": \"Cliente não encontrado.\"}";

        Double precoUnitario = estrategia.calcular(coxinha.getPreco());
        this.precoTotalCobrado = precoUnitario * quantidade; // calcula preço * quantidade

        Double trocoNecessario = valorNota - precoTotalCobrado; // calcula troco

        if (trocoNecessario < 0) {
            return "{\"status\": \"erro\", \"mensagem\": \"Valor em nota é insuficiente para pagar as " + quantidade + " coxinhas.\"}";
        }
        if (!caixa.validarTroco(trocoNecessario)) {
            return "{\"status\": \"erro\", \"mensagem\": \"Sem cédulas suficientes de troco no caixa.\"}";
        }

        caixa.atualizarEstoque(valorNota); // se o troco for valido atualiza estoque
        cliente.setSaldo(cliente.getSaldo() - precoTotalCobrado); // Subtrai saldo do cliente

        //cria e salva o procedimento na tabela Movimentacao
        movimentacaoGerada = new Movimentacao();
        movimentacaoGerada.setData(LocalDateTime.now());
        movimentacaoGerada.setValorNota(valorNota);
        movimentacaoGerada.setTipoSabor(quantidade + "x " + coxinha.getSabor());
        movimentacaoGerada.setCliente(cliente);
        movimentacaoGerada.processarTransacao();
        
        cliente.getMovimentacoes().add(movimentacaoGerada);
        
        dao.save(cliente);

        
        // CHAMADA DO TEMPLATE METHOD: Executa e exibe o fluxo rígido de preparo
        String preparoSimulado = coxinha.prepararLanche();  // Executa o Template Method
        System.out.println("--- LOG DE PREPARO (Template Method) ---");
        System.out.println(preparoSimulado); 
        System.out.println("----------------------------------------");

        return "{\"status\": \"sucesso\", \"mensagem\": \"Pedido de " + quantidade + " coxinha(s) de " + coxinha.getSabor() + " realizado! Total: R$ " + precoTotalCobrado + ". Troco: R$ " + trocoNecessario + "\"}";
    }

    @Override
    public String desfazer() {
        Cliente cliente = dao.findById(clienteId); // vai ate a lista de compras do cliente
        if (cliente == null) 
        	return "{\"status\": \"erro\", \"mensagem\": \"Cliente não encontrado para estorno.\"}";

        if (cliente.getMovimentacoes() != null && movimentacaoGerada != null) {
            cliente.getMovimentacoes().remove(movimentacaoGerada); //remove a movimentacaoGerada anteriormente
        }

        cliente.setSaldo(cliente.getSaldo() + this.precoTotalCobrado); // Pega a variavel que guardou o valor cobrado e soma no saldo do cliente
        dao.save(cliente); // salva no banco

        return "{\"status\": \"sucesso\", \"mensagem\": \"Estorno concluído! R$ " + precoTotalCobrado + " devolvido ao saldo.\"}";
    }
}
