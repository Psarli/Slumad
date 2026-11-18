
package com.slumad.loja.controller;

import com.slumad.loja.model.Produto;
import com.slumad.loja.repository.ProdutoRepository;
import com.slumad.loja.repository.VendaRepository;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class PaginaController {

    private final ProdutoRepository produtoRepository;
    private final VendaRepository vendaRepository;

    public PaginaController(
            ProdutoRepository produtoRepository,
            VendaRepository vendaRepository) {

        this.produtoRepository = produtoRepository;
        this.vendaRepository = vendaRepository;
    }

    @GetMapping("/")
    public String abrirInicio() {
        return "redirect:/html/landing.html";
    }

    // Abre o cadastro e lista os produtos
    @GetMapping({"/cadastro", "/html/cad_prod.html"})
    public String abrirCadastro(
            @RequestParam(required = false) Integer id,
            Model model) {

        List<Produto> produtos = produtoRepository.findAll();
        model.addAttribute("produtos", produtos);

        if (id != null) {
            produtoRepository.findById(id).ifPresent(produto ->
                model.addAttribute("selecionado", produto)
            );
        }

        return "cad_prod";
    }

    // Cadastra um novo produto
    @PostMapping("/cadastro/salvar")
    public String salvarProduto(@ModelAttribute Produto produto) {

        produto.setIdProduto(null);
        produtoRepository.save(produto);

        return "redirect:/cadastro";
    }

    // Atualiza um produto existente
    @PostMapping("/cadastro/atualizar")
    public String atualizarProduto(
            @ModelAttribute Produto produto) {

        Integer id = produto.getIdProduto();

        if (id == null || !produtoRepository.existsById(id)) {
            return "redirect:/cadastro";
        }

        produtoRepository.save(produto);

        return "redirect:/cadastro";
    }

    // Exclui o produto selecionado
    @PostMapping("/cadastro/excluir")
    public String excluirProduto(
            @RequestParam(required = false) Integer idProduto,
            RedirectAttributes redirectAttributes) {

        if (idProduto == null || !produtoRepository.existsById(idProduto)) {
            return "redirect:/cadastro";
        }

        if (vendaRepository.existsByProduto_IdProduto(idProduto)) {
            redirectAttributes.addFlashAttribute(
                    "erro",
                    "Não é possível excluir um produto com vendas registradas."
            );
            return "redirect:/cadastro";
        }

        produtoRepository.deleteById(idProduto);
        return "redirect:/cadastro";
    }
}
