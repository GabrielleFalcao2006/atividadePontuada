package com.example.atv_pontuada.controller;


import com.example.atv_pontuada.model.ClienteModel;
import com.example.atv_pontuada.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/clientes")
public class ClienteController {
    @Autowired
    private ClienteService service;

    @GetMapping
    public List<ClienteModel>listar(){
        return service.listar();
    }

    @PostMapping
    public ResponseEntity<Map<String, String>>save(@RequestBody ClienteModel model){
        service.salvar(model);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(Map.of("Mensagem:", "Cliente salvo com sucesso!"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>>atualizar(
            @PathVariable Long id,
            @RequestBody ClienteModel model){
        service.atualizar(id, model);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(Map.of("Mensagem: ","Cliente atualizado com sucesso!"));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>>excluir(@PathVariable Long id){
        service.excluir(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(Map.of("Mensagem: ", "Cliente deletado com sucesso!"));
    }
}
