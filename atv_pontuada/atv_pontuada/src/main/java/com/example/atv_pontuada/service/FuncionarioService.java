package com.example.atv_pontuada.service;


import com.example.atv_pontuada.model.ClienteModel;
import com.example.atv_pontuada.model.FuncionarioModel;
import com.example.atv_pontuada.repository.ClienteRepository;
import com.example.atv_pontuada.repository.FuncionarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FuncionarioService {

    @Autowired
    private FuncionarioRepository repository;

    public List<FuncionarioModel> listar(){
        return repository.findAll();
    }

    public FuncionarioModel salvar(FuncionarioModel model){
        if(repository.findByEmail(model.getEmail()).isPresent()){
            throw new RuntimeException("Funcionário já cadastrado!");
        }
        return repository.save(model);
    }

    public FuncionarioModel atualizar(Long id,FuncionarioModel model){
        if(!repository.existsById(id)){
            throw new IllegalArgumentException("Funcinário não encontrado!");
        }
        model.setId(id);
        return repository.save(model);
    }

    public void excluir(Long id){
        if(!repository.existsById(id)){
            throw new IllegalArgumentException("Funcionário não encontrado");
        }
        repository.deleteById(id);
    }
}
