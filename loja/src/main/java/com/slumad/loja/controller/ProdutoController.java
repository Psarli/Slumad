
package com.slumad.loja.controller;

import com.slumad.loja.model.Produto;
import com.slumad.loja.repository.ProdutoRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.List;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

    private final ProdutoRepository repository;

    public ProdutoController(ProdutoRepository repository) {
        this.repository = repository;
    }

    // Lista todos os produtos do banco
    @GetMapping
    public List<Produto> listarProdutos() {
        return repository.findAll();
    }

    // Cadastra um novo produto no banco
    @PostMapping
    public ResponseEntity<Produto> salvarProduto(
            @RequestBody Produto produto) {

        produto.setIdProduto(null);

        Produto salvo = repository.save(produto);

        return ResponseEntity.ok(salvo);
    }

    // Atualiza um produto existente
    @PutMapping("/{id}")
    public ResponseEntity<Produto> atualizarProduto(
            @PathVariable Integer id,
            @RequestBody Produto produto) {

        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        produto.setIdProduto(id);

        Produto atualizado = repository.save(produto);

        return ResponseEntity.ok(atualizado);
    }

    // Exclui um produto pelo ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluirProduto(
            @PathVariable Integer id) {

        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        repository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}
