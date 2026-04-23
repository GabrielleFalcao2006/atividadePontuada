package com.example.atv_pontuada.repository;

import com.example.atv_pontuada.model.ProdutoModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProndutoRepository extends JpaRepository<ProdutoModel,Long> {

    Optional<ProdutoModel>findByLote(String lote);
}
