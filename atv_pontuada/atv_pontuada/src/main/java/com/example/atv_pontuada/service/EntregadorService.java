package com.example.atv_pontuada.service;


import com.example.atv_pontuada.model.ClienteModel;
import com.example.atv_pontuada.model.EntregadorModel;
import com.example.atv_pontuada.repository.EntregadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EntregadorService {

    @Autowired
    private EntregadorRepository repository;

    public List<EntregadorModel>listar(){
        return repository.findAll();
    }

    public EntregadorModel salvar(EntregadorModel model){
        if(repository.findByEmail(model.getEmail()).isPresent()){
            throw new RuntimeException("Entregador já cadastrado!");
        }
        return repository.save(model);
    }

    public EntregadorModel atualizar(Long id,EntregadorModel model){
        if(!repository.existsById(id)){
            throw new IllegalArgumentException("Entregador não encontrado!");
        }
        model.setId(id);
        return repository.save(model);
    }

    public void excluir(Long id){
        if(!repository.existsById(id)){
            throw new IllegalArgumentException("Entregador não encontrado");
        }
        repository.deleteById(id);
    }
}
