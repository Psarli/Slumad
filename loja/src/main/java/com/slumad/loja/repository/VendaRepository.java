
package com.slumad.loja.repository;

import com.slumad.loja.model.Venda;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VendaRepository extends JpaRepository<Venda, Integer> {

    boolean existsByProduto_IdProduto(Integer idProduto);
}
