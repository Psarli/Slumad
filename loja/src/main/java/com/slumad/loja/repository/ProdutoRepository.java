
package com.slumad.loja.repository;

import com.slumad.loja.model.Produto;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Integer> {

    Optional<Produto> findByNomeIgnoreCase(String nome);
}
