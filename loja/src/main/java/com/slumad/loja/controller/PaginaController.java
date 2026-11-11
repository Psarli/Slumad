
package com.slumad.loja.controller;

import com.slumad.loja.model.Produto;
import com.slumad.loja.repository.ProdutoRepository;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PaginaController {

    private final ProdutoRepository produtoRepository;

    public PaginaController(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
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
            @RequestParam Integer idProduto) {

        if (produtoRepository.existsById(idProduto)) {
            produtoRepository.deleteById(idProduto);
        }

        return "redirect:/cadastro";
    }
}
