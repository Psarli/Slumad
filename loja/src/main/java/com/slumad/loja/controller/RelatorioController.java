package com.slumad.loja.controller;

import com.slumad.loja.model.Venda;
import com.slumad.loja.repository.ProdutoRepository;
import com.slumad.loja.repository.VendaRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class RelatorioController {

    private final ProdutoRepository produtoRepository;
    private final VendaRepository vendaRepository;

    public RelatorioController(
            ProdutoRepository produtoRepository,
            VendaRepository vendaRepository) {

        this.produtoRepository = produtoRepository;
        this.vendaRepository = vendaRepository;
    }

    @GetMapping({"/relatorios", "/html/relatorio.html"})
    public String abrirRelatorios(
            @RequestParam(required = false) Integer idProduto,
            @RequestParam(required = false) LocalDate dataInicio,
            @RequestParam(required = false) LocalDate dataFinal,
            Model model) {

        // Busca as vendas registradas no MySQL
        List<Venda> vendas = vendaRepository.findAll();

        // Filtra por produto e período
        List<Venda> vendasFiltradas = vendas.stream()
                .filter(venda
                        -> idProduto == null
                        || venda.getProduto().getIdProduto().equals(idProduto)
                )
                .filter(venda
                        -> dataInicio == null
                        || !venda.getDataVenda().toLocalDate()
                                .isBefore(dataInicio)
                )
                .filter(venda
                        -> dataFinal == null
                        || !venda.getDataVenda().toLocalDate()
                                .isAfter(dataFinal)
                )
                .toList();

        // Calcula o valor total das vendas encontradas
        BigDecimal total = vendasFiltradas.stream()
                .map(venda
                        -> venda.getValorUnitario().multiply(
                                BigDecimal.valueOf(venda.getQuantidade())
                        )
                )
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        model.addAttribute("produtos", produtoRepository.findAll());
        model.addAttribute("vendas", vendasFiltradas);
        model.addAttribute("total", total);

        // Mantém os filtros preenchidos
        model.addAttribute("idProduto", idProduto);
        model.addAttribute("dataInicio", dataInicio);
        model.addAttribute("dataFinal", dataFinal);

        return "relatorio";
    }

    // Limpa os filtros e deixa o relatório sem resultados
    @GetMapping("/relatorios/limpar")
    public String limparFiltros(Model model) {
        model.addAttribute("produtos", produtoRepository.findAll());
        model.addAttribute("vendas", List.of());
        model.addAttribute("total", BigDecimal.ZERO);

        return "relatorio";
    }

}
