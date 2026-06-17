package com.sistema.coxinha.controller;

import com.sistema.coxinha.model.Movimentacao;
import com.sistema.coxinha.facade.SistemaFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/coxinhas")
public class CoxinhaController {

    @Autowired
    private SistemaFacade facade; // O controlador acessa apenas a Facade unificada

    @PostMapping("/pedido")
    public String realizarPedido(
            @RequestParam Long clienteId, 
            @RequestParam String sabor, 
            @RequestParam Double valorNota,
            @RequestParam Integer quantidade,
            @RequestParam(defaultValue = "false") boolean usarPromocao) {
        return facade.processarPedido(clienteId, sabor, valorNota, quantidade, usarPromocao);
    }

    @PostMapping("/estorno/{pedidoId}")
    public String estornarPedido(@PathVariable Long pedidoId) {
        return facade.desfazerPedido(pedidoId);
    }

    @PostMapping("/login")
    public String login(@RequestParam String nome, @RequestParam String senha) {
        return facade.autenticarCliente(nome, senha);
    }

    @GetMapping("/historico")
    public List<Movimentacao> obtenerHistorico(@RequestParam Long clienteId) {
        return facade.buscarHistoricoConsumo(clienteId);
    }
}
