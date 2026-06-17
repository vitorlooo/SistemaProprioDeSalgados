package com.sistema.coxinha.persistence;

import com.sistema.coxinha.model.Cliente;
import com.sistema.coxinha.model.Movimentacao; // ADICIONADO: Import da classe Movimentacao
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.List; // ADICIONADO: Import da List do Java

@Repository  // diz que essa classe é responsavel por acessar dados do banco
public class ClienteDAOImpl implements ClienteDAO {

    @PersistenceContext
    private EntityManager em;

    @Override
    @Transactional
    public void save(Cliente c) { //Salva um cliente
        if (c.getId() == null) { 
        	em.persist(c); 
        }else{ 
        	em.merge(c); }
    }

    @Override
    @Transactional(readOnly = true)
    public Cliente findById(Long id) { //Busca cliente por id
        return em.find(Cliente.class, id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Movimentacao> findHistoricoByClienteId(Long clienteId) { //Retorna todas as movimentações do cliente
        return em.createQuery("SELECT m FROM Movimentacao m WHERE m.cliente.id = :clienteId ORDER BY m.data DESC", Movimentacao.class)
                 .setParameter("clienteId", clienteId)
                 .getResultList();
    }

    @Override
    @Transactional(readOnly = true)
    public Cliente findByNome(String nome) { //Busca cliente por nome
        try {
            return em.createQuery("SELECT c FROM Cliente c WHERE c.nome = :nome", Cliente.class)
                     .setParameter("nome", nome)
                     .getSingleResult();
        } catch (NoResultException e) {
            return null; 
        }
    }
}
