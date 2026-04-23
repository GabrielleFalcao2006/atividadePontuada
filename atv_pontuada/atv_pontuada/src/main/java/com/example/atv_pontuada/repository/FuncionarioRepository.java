package com.example.atv_pontuada.repository;

import com.example.atv_pontuada.model.FuncionarioModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FuncionarioRepository extends JpaRepository<FuncionarioModel,Long> {

    Optional<FuncionarioModel>findByEmail(String email);
}
