package com.example.atv_pontuada.controller;

import com.example.atv_pontuada.model.ClienteModel;
import com.example.atv_pontuada.model.EntregadorModel;
import com.example.atv_pontuada.service.ClienteService;
import com.example.atv_pontuada.service.EntregadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/entregadores")
public class EntregadorController {

    @Autowired
    private EntregadorService service;

    @GetMapping
    public List<EntregadorModel> listar(){
        return service.listar();
    }

    @PostMapping
    public ResponseEntity<Map<String, String>> save(@RequestBody EntregadorModel model){
        service.salvar(model);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(Map.of("Mensagem:", "Entregador salvo com sucesso!"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>>atualizar(
            @PathVariable Long id,
            @RequestBody EntregadorModel model){
        service.atualizar(id, model);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(Map.of("Mensagem: ","Entregador atualizado com sucesso!"));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>>excluir(@PathVariable Long id){
        service.excluir(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(Map.of("Mensagem: ", "Entregador deletado com sucesso!"));
    }
}
