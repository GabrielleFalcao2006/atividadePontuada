package com.example.atv_pontuada.service;


import com.example.atv_pontuada.model.ClienteModel;
import com.example.atv_pontuada.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository repository;

    public List<ClienteModel>listar(){
        return repository.findAll();
    }

    public ClienteModel salvar(ClienteModel model){
        if(repository.findByEmail(model.getEmail()).isPresent()){
            throw new RuntimeException("Cliente já cadastrado!");
        }
            return repository.save(model);
    }

    public ClienteModel atualizar(Long id,ClienteModel model){
        if(!repository.existsById(id)){
            throw new IllegalArgumentException("Cliente não encontrado!");
        }
        model.setId(id);
        return repository.save(model);
    }

    public void excluir(Long id){
        if(!repository.existsById(id)){
            throw new IllegalArgumentException("Cliente não encontrado");
        }
       repository.deleteById(id);
    }
}
