
package com.slumad.loja.service;

import com.slumad.loja.model.Produto;
import com.slumad.loja.model.Venda;
import com.slumad.loja.repository.ProdutoRepository;
import com.slumad.loja.repository.VendaRepository;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class VendaService {

    private final ProdutoRepository produtoRepository;
    private final VendaRepository vendaRepository;

    public VendaService(
            ProdutoRepository produtoRepository,
            VendaRepository vendaRepository) {

        this.produtoRepository = produtoRepository;
        this.vendaRepository = vendaRepository;
    }

    @Transactional
    public void registrarVenda(Integer idProduto, Integer quantidade) {

        if (quantidade == null || quantidade <= 0) {
            throw new IllegalArgumentException(
                "A quantidade deve ser maior que zero."
            );
        }

        Produto produto = produtoRepository.findById(idProduto)
            .orElseThrow(() -> new IllegalArgumentException(
                "Produto não encontrado."
            ));

        if (produto.getQuantidade() < quantidade) {
            throw new IllegalArgumentException(
                "Quantidade insuficiente em estoque."
            );
        }

        produto.setQuantidade(
            produto.getQuantidade() - quantidade
        );

        Venda venda = new Venda();

        venda.setProduto(produto);
        venda.setQuantidade(quantidade);
        venda.setValorUnitario(produto.getPrecoAtual());
        venda.setDataVenda(LocalDateTime.now());

        produtoRepository.save(produto);
        vendaRepository.save(venda);
    }
}
