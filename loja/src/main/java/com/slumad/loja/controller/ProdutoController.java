
package com.slumad.loja.controller;

import com.slumad.loja.model.Produto;
import com.slumad.loja.repository.ProdutoRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

    private final ProdutoRepository repository;

    public ProdutoController(ProdutoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Produto> listarProdutos() {
        return repository.findAll();
    }
}
