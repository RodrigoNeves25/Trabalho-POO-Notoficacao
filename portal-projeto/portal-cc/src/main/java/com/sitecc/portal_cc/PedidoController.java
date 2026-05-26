package com.sitecc.portal_cc;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping("/venda")
    public ResponseEntity<Pedido> realizarVenda(@RequestBody Pedido pedido) {
        // O garçom (Controller) entrega o pedido para o cérebro (Service)
        Pedido novoPedido = pedidoService.realizarVenda(pedido);
        
        // Retorna o pedido salvo com o status 200 (OK) ou 201 (Created)
        return ResponseEntity.ok(novoPedido);
    }
}