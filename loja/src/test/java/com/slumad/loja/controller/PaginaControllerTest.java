package com.slumad.loja.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import com.slumad.loja.repository.ProdutoRepository;
import com.slumad.loja.repository.VendaRepository;
import com.slumad.loja.service.ProdutoService;
import org.junit.jupiter.api.Test;
import org.springframework.web.servlet.mvc.support.RedirectAttributesModelMap;

class PaginaControllerTest {

    private final ProdutoRepository produtoRepository = mock(ProdutoRepository.class);
    private final VendaRepository vendaRepository = mock(VendaRepository.class);
    private final ProdutoService produtoService = mock(ProdutoService.class);
    private final PaginaController controller =
            new PaginaController(produtoRepository, vendaRepository, produtoService);

    @Test
    void ignoresProductThatWasAlreadyDeleted() {
        when(produtoRepository.existsById(7)).thenReturn(false);

        assertEquals(
                "redirect:/cadastro",
                controller.excluirProduto(7, new RedirectAttributesModelMap())
        );

        verify(produtoRepository, never()).deleteById(7);
        verifyNoInteractions(vendaRepository);
    }

    @Test
    void blocksDeletingProductWithSalesAndShowsMessage() {
        when(produtoRepository.existsById(7)).thenReturn(true);
        when(vendaRepository.existsByProduto_IdProduto(7)).thenReturn(true);
        RedirectAttributesModelMap redirectAttributes = new RedirectAttributesModelMap();

        assertEquals(
                "redirect:/cadastro",
                controller.excluirProduto(7, redirectAttributes)
        );

        assertEquals(
                "Não é possível excluir um produto com vendas registradas.",
                redirectAttributes.getFlashAttributes().get("erro")
        );
        verify(produtoRepository, never()).deleteById(7);
    }

    @Test
    void deletesProductWithoutSales() {
        when(produtoRepository.existsById(7)).thenReturn(true);
        when(vendaRepository.existsByProduto_IdProduto(7)).thenReturn(false);

        assertEquals(
                "redirect:/cadastro",
                controller.excluirProduto(7, new RedirectAttributesModelMap())
        );

        verify(produtoRepository).deleteById(7);
    }
}
