package com.example.atv_pontuada.controller;

import com.example.atv_pontuada.model.EntregadorModel;
import com.example.atv_pontuada.model.FuncionarioModel;
import com.example.atv_pontuada.service.EntregadorService;
import com.example.atv_pontuada.service.FuncionarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/funcionarios")
public class FuncionarioController {

    @Autowired
    private FuncionarioService service;

    @GetMapping
    public List<FuncionarioModel> listar(){
        return service.listar();
    }

    @PostMapping
    public ResponseEntity<Map<String, String>> save(@RequestBody FuncionarioModel model){
        service.salvar(model);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(Map.of("Mensagem:", "Funcionário salvo com sucesso!"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>>atualizar(
            @PathVariable Long id,
            @RequestBody FuncionarioModel model){
        service.atualizar(id, model);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(Map.of("Mensagem: ","Funcionário atualizado com sucesso!"));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>>excluir(@PathVariable Long id){
        service.excluir(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(Map.of("Mensagem: ", "Funcionário deletado com sucesso!"));
    }
}
