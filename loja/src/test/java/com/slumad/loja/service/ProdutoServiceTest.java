package com.slumad.loja.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.slumad.loja.model.Produto;
import com.slumad.loja.repository.ProdutoRepository;
import java.math.BigDecimal;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class ProdutoServiceTest {

    private final ProdutoRepository produtoRepository = mock(ProdutoRepository.class);
    private final ProdutoService service = new ProdutoService(produtoRepository);

    @Test
    void addsQuantityAndStockToExistingProductWithoutChangingItsIdOrPrice() {
        Produto existente = new Produto();
        existente.setIdProduto(7);
        existente.setNome("Açaí");
        existente.setQuantidade(5);
        existente.setEstoque(new BigDecimal("10.00"));
        existente.setPrecoAtual(new BigDecimal("12.50"));

        Produto cadastro = new Produto();
        cadastro.setIdProduto(99);
        cadastro.setNome("açaí");
        cadastro.setQuantidade(3);
        cadastro.setEstoque(new BigDecimal("20.00"));
        cadastro.setPrecoAtual(new BigDecimal("15.00"));

        when(produtoRepository.findByNomeIgnoreCase("açaí"))
                .thenReturn(Optional.of(existente));
        when(produtoRepository.save(existente)).thenReturn(existente);

        Produto resultado = service.registrarProduto(cadastro);

        assertEquals(7, resultado.getIdProduto());
        assertEquals(8, resultado.getQuantidade());
        assertEquals(new BigDecimal("12.50"), resultado.getPrecoAtual());
        assertEquals(new BigDecimal("30.00"), resultado.getEstoque());
        verify(produtoRepository).save(existente);
    }

    @Test
    void preservesExistingStockWhenNewStockIsNotProvided() {
        Produto existente = new Produto();
        existente.setIdProduto(7);
        existente.setNome("Açaí");
        existente.setQuantidade(5);
        existente.setEstoque(new BigDecimal("10.00"));

        Produto cadastro = new Produto();
        cadastro.setNome("Açaí");
        cadastro.setQuantidade(3);

        when(produtoRepository.findByNomeIgnoreCase("Açaí"))
                .thenReturn(Optional.of(existente));
        when(produtoRepository.save(existente)).thenReturn(existente);

        Produto resultado = service.registrarProduto(cadastro);

        assertEquals(8, resultado.getQuantidade());
        assertEquals(new BigDecimal("10.00"), resultado.getEstoque());
    }

    @Test
    void savesNewProductWhenNameDoesNotExist() {
        Produto cadastro = new Produto();
        cadastro.setIdProduto(99);
        cadastro.setNome("Morango");
        cadastro.setQuantidade(3);

        when(produtoRepository.findByNomeIgnoreCase("Morango"))
                .thenReturn(Optional.empty());
        when(produtoRepository.save(cadastro)).thenReturn(cadastro);

        Produto resultado = service.registrarProduto(cadastro);

        assertNull(resultado.getIdProduto());
        verify(produtoRepository).save(cadastro);
    }
}
