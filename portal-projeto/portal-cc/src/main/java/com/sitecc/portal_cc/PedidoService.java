package com.sitecc.portal_cc;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ProdutoRepository produtoRepository;
    private final NotificaoService notificacaoService;
    private final UsuarioRepository usuarioRepository;
    private final VendedorRepository vendedorRepository;

    public PedidoService(PedidoRepository pedidoRepository, 
                         ProdutoRepository produtoRepository, 
                         NotificaoService notificacaoService, 
                         UsuarioRepository usuarioRepository, 
                         VendedorRepository vendedorRepository) {
        this.pedidoRepository = pedidoRepository;
        this.produtoRepository = produtoRepository;
        this.notificacaoService = notificacaoService;
        this.usuarioRepository = usuarioRepository;
        this.vendedorRepository = vendedorRepository;
    }

    @Transactional 
    public Pedido realizarVenda(Pedido pedido) {
        // --- DEBUG: Adicionado para vermos o que o JSON enviou ---
        if (pedido.getProduto() != null) {
            System.out.println("DEBUG: Buscando Produto ID: " + pedido.getProduto().getId());
        } else {    
            System.out.println("DEBUG: ERRO - Objeto Produto é NULO no JSON");
        }
        // ---------------------------------------------------------

        Produto produtoVendido = produtoRepository.findById(pedido.getProduto().getId())
            .orElseThrow(() -> new RuntimeException("Produto com ID " + pedido.getProduto().getId() + " não encontrado!"));

        Double preco = produtoVendido.getPreco() != null ? produtoVendido.getPreco() : 0.0;
        pedido.setValorTotal(preco * pedido.getQuantidade());
        pedido.setDataVenda(LocalDateTime.now());
        
        Pedido pedidoSalvo = pedidoRepository.save(pedido);

        Usuario usuarioReal = usuarioRepository.findById(pedido.getUsuario().getId())
            .orElseThrow(() -> new RuntimeException("Usuário não encontrado!"));
            
        Vendedor vendedor = vendedorRepository.findById(produtoVendido.getVendedorResponsavel().getId())
            .orElseThrow(() -> new RuntimeException("Vendedor não encontrado!"));

        notificacaoService.enviarEmail(
            usuarioReal.getEmail(),
            "Confirmação de Compra - Site CC",
            "Olá " + usuarioReal.getNome() + ", seu pedido do produto " + produtoVendido.getNome() + " foi realizado com sucesso!" 
        );

        notificacaoService.enviarEmail(
            vendedor.getEmail(),
            "Alerta de Venda - Site CC",
            "Atenção " + vendedor.getNome() + ", o produto " + produtoVendido.getNome() + " foi vendido e o estoque foi atualizado."
        );

        return pedidoSalvo;
    }
}