package com.sistema.coxinha.persistence;

import com.sistema.coxinha.model.Cliente;
import com.sistema.coxinha.model.Movimentacao;
import java.util.List;

public interface ClienteDAO {
    void save(Cliente c);
    Cliente findById(Long id);
    
    List<Movimentacao> findHistoricoByClienteId(Long clienteId);
    Cliente findByNome(String nome);
}
