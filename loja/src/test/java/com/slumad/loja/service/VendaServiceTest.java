package com.slumad.loja.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.slumad.loja.model.Produto;
import com.slumad.loja.model.Venda;
import com.slumad.loja.repository.ProdutoRepository;
import com.slumad.loja.repository.VendaRepository;
import java.math.BigDecimal;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

class VendaServiceTest {

    private final ProdutoRepository produtoRepository = mock(ProdutoRepository.class);
    private final VendaRepository vendaRepository = mock(VendaRepository.class);
    private final VendaService service =
            new VendaService(produtoRepository, vendaRepository);

    @Test
    void recordsTheProductPriceAtSaleTime() {
        Produto produto = new Produto();
        produto.setIdProduto(12);
        produto.setQuantidade(8);
        produto.setPrecoAtual(new BigDecimal("12.35"));
        when(produtoRepository.findById(12)).thenReturn(Optional.of(produto));

        service.registrarVenda(12, 3);

        ArgumentCaptor<Venda> vendaCaptor = ArgumentCaptor.forClass(Venda.class);
        verify(vendaRepository).save(vendaCaptor.capture());
        assertEquals(new BigDecimal("12.35"), vendaCaptor.getValue().getValorUnitario());
        assertEquals(5, produto.getQuantidade());
        verify(produtoRepository).save(produto);
    }
}
