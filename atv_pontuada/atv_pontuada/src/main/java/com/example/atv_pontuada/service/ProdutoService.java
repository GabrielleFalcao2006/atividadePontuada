package com.example.atv_pontuada.service;


import com.example.atv_pontuada.model.ClienteModel;
import com.example.atv_pontuada.model.ProdutoModel;
import com.example.atv_pontuada.repository.ClienteRepository;
import com.example.atv_pontuada.repository.ProndutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    @Autowired
    private ProndutoRepository repository;

    public List<ProdutoModel> listar(){
        return repository.findAll();
    }

    public ProdutoModel salvar(ProdutoModel model){
        if(repository.findByLote(model.getLote()).isPresent()){
            throw new RuntimeException("Produto já cadastrado!");
        }
        return repository.save(model);
    }

    public ProdutoModel atualizar(Long id,ProdutoModel model){
        if(!repository.existsById(id)){
            throw new IllegalArgumentException("Produto não encontrado!");
        }
        model.setId(id);
        return repository.save(model);
    }

    public void excluir(Long id){
        if(!repository.existsById(id)){
            throw new IllegalArgumentException("Produto não encontrado");
        }
        repository.deleteById(id);
    }
}
