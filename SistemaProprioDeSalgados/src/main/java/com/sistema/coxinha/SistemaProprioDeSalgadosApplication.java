package com.sistema.coxinha;

import com.sistema.coxinha.model.Cliente;
import com.sistema.coxinha.persistence.ClienteDAO;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.transaction.annotation.Transactional; // IMPORTANTE

@SpringBootApplication
public class SistemaProprioDeSalgadosApplication {

    public static void main(String[] args) {
        SpringApplication.run(SistemaProprioDeSalgadosApplication.class, args);
    }

    @Bean
    @Transactional // Garante que o EntityManager salve de verdade e confirme (commit) no H2
    public CommandLineRunner alimentarBancoDeDados(ClienteDAO dao) {
        return args -> {
            // Remove qualquer lixo anterior se houver e força a inserção limpa
            Cliente joao = new Cliente(null, "João", 100.00, "1234");
            dao.save(joao);
            
            Cliente maria = new Cliente(null, "Maria", 50.00, "abcd");
            dao.save(maria);
            
            System.out.println("=================================================");
            System.out.println("🚀 BANCO DE DADOS H2 ALIMENTADO COM SUCESSO!");
            System.out.println("Cliente: João | Senha: 1234 | Saldo: R$ 100,00");
            System.out.println("Cliente 2: Maria | Senha: abcd | Saldo: R$ 50,00");
            System.out.println("=================================================");
        };
    }
}


// http://localhost:8080/index.html
// http://localhost:8080/h2-console
// jdbc:h2:mem:coxinhadb