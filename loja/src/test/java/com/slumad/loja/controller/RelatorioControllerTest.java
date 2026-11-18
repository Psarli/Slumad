package com.slumad.loja.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.slumad.loja.repository.ProdutoRepository;
import com.slumad.loja.repository.VendaRepository;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.ui.ExtendedModelMap;

class RelatorioControllerTest {

    private final ProdutoRepository produtoRepository = mock(ProdutoRepository.class);
    private final VendaRepository vendaRepository = mock(VendaRepository.class);
    private final RelatorioController controller =
            new RelatorioController(produtoRepository, vendaRepository);

    @Test
    void clearingFiltersReturnsAnEmptyReport() {
        when(produtoRepository.findAll()).thenReturn(List.of());
        ExtendedModelMap model = new ExtendedModelMap();

        assertEquals("relatorio", controller.limparFiltros(model));
        assertEquals(List.of(), model.getAttribute("vendas"));
        assertEquals(BigDecimal.ZERO, model.getAttribute("total"));
        assertNull(model.getAttribute("idProduto"));
        assertNull(model.getAttribute("dataInicio"));
        assertNull(model.getAttribute("dataFinal"));
        verify(vendaRepository, never()).findAll();
    }
}
