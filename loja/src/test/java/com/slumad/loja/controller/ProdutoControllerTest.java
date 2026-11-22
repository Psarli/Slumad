package com.slumad.loja.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.slumad.loja.repository.ProdutoRepository;
import com.slumad.loja.repository.VendaRepository;
import com.slumad.loja.service.ProdutoService;
import org.junit.jupiter.api.Test;

class ProdutoControllerTest {

    private final ProdutoRepository produtoRepository = mock(ProdutoRepository.class);
    private final VendaRepository vendaRepository = mock(VendaRepository.class);
    private final ProdutoService produtoService = mock(ProdutoService.class);
    private final ProdutoController controller =
            new ProdutoController(produtoRepository, vendaRepository, produtoService);

    @Test
    void returnsConflictWhenProductHasSales() {
        when(produtoRepository.existsById(7)).thenReturn(true);
        when(vendaRepository.existsByProduto_IdProduto(7)).thenReturn(true);

        assertEquals(409, controller.excluirProduto(7).getStatusCode().value());
        verify(produtoRepository, never()).deleteById(7);
    }
}
