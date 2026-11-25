
package com.slumad.loja.controller;

import com.slumad.loja.model.Produto;
import com.slumad.loja.repository.ProdutoRepository;
import com.slumad.loja.service.VendaService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class VendaController {

    private final ProdutoRepository produtoRepository;
    private final VendaService vendaService;

    public VendaController(
            ProdutoRepository produtoRepository,
            VendaService vendaService) {

        this.produtoRepository = produtoRepository;
        this.vendaService = vendaService;
    }

    // Abre a página e carrega os produtos do MySQL
    @GetMapping({"/vendas", "/html/reg_venda.html"})
    public String abrirVendas(
            @RequestParam(required = false) Integer idProduto,
            Model model) {

        model.addAttribute(
            "produtos",
            produtoRepository.findAll()
        );

        // Busca o produto selecionado para mostrar o preço
        if (idProduto != null) {

            Produto produto = produtoRepository
                .findById(idProduto)
                .orElse(null);

            if (produto != null) {
                model.addAttribute("selecionado", produto);
            }
        }

        return "reg_venda";
    }

    // Registra a venda no banco de dados
    @PostMapping("/vendas/registrar")
    public String registrarVenda(
            @RequestParam Integer idProduto,
            @RequestParam Integer quantidade,
            RedirectAttributes redirectAttributes) {

        try {

            vendaService.registrarVenda(idProduto, quantidade);

            redirectAttributes.addFlashAttribute(
                "sucesso",
                "Venda registrada com sucesso!"
            );

        } catch (IllegalArgumentException erro) {

            redirectAttributes.addFlashAttribute(
                "erro",
                erro.getMessage()
            );
        }

        return "redirect:/vendas";
    }
}
