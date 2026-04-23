package com.example.atv_pontuada.repository;

import com.example.atv_pontuada.model.EntregadorModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EntregadorRepository extends JpaRepository<EntregadorModel,Long> {

    Optional<EntregadorModel> findByEmail(String email);
}
