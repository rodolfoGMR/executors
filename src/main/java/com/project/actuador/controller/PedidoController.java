package com.project.actuador.controller;

import com.project.actuador.service.actuadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class PedidoController {

    @Autowired
    private actuadorService service;


    @PostMapping("/pedido")
    public void criarPedido() {
        service.adicionar("pedido");
    }

}
