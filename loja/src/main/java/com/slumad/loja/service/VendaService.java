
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

    // Registra uma venda e desconta a quantidade disponível
    @Transactional
    public void registrarVenda(Integer idProduto, Integer quantidade) {

        // Verifica se a quantidade informada é válida
        if (quantidade == null || quantidade <= 0) {
            throw new IllegalArgumentException(
                "A quantidade deve ser maior que zero."
            );
        }

        // Busca o produto cadastrado no banco
        Produto produto = produtoRepository.findById(idProduto)
            .orElseThrow(() -> new IllegalArgumentException(
                "Produto não encontrado."
            ));

        // Verifica se existem unidades suficientes
        if (produto.getQuantidade() < quantidade) {
            throw new IllegalArgumentException(
                "Quantidade insuficiente em estoque."
            );
        }

        // Desconta as unidades vendidas
        produto.setQuantidade(
            produto.getQuantidade() - quantidade
        );

        // Cria o registro da venda
        Venda venda = new Venda();

        venda.setProduto(produto);
        venda.setQuantidade(quantidade);
        venda.setValorUnitario(produto.getPrecoAtual());
        venda.setDataVenda(LocalDateTime.now());

        // Salva as alterações na mesma transação
        produtoRepository.save(produto);
        vendaRepository.save(venda);
    }
}
