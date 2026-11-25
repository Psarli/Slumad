
package com.slumad.loja.controller;

import com.slumad.loja.model.Produto;
import com.slumad.loja.repository.ProdutoRepository;
import com.slumad.loja.repository.VendaRepository;
import com.slumad.loja.service.ProdutoService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.List;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

    private final ProdutoRepository repository;
    private final VendaRepository vendaRepository;
    private final ProdutoService produtoService;

    public ProdutoController(
            ProdutoRepository repository,
            VendaRepository vendaRepository,
            ProdutoService produtoService) {

        this.repository = repository;
        this.vendaRepository = vendaRepository;
        this.produtoService = produtoService;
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

        Produto salvo = produtoService.registrarProduto(produto);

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

        if (vendaRepository.existsByProduto_IdProduto(id)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        repository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}
