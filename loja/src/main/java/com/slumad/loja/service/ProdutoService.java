package com.slumad.loja.service;

import com.slumad.loja.model.Produto;
import com.slumad.loja.repository.ProdutoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    @Transactional
    public Produto registrarProduto(Produto produto) {
        produto.setIdProduto(null);

        return produtoRepository.findByNomeIgnoreCase(produto.getNome())
                .map(produtoExistente -> {
                    produtoExistente.setQuantidade(
                            produtoExistente.getQuantidade() + produto.getQuantidade()
                    );
                    if (produto.getEstoque() != null) {
                        produtoExistente.setEstoque(
                                produtoExistente.getEstoque().add(produto.getEstoque())
                        );
                    }
                    return produtoRepository.save(produtoExistente);
                })
                .orElseGet(() -> produtoRepository.save(produto));
    }
}
