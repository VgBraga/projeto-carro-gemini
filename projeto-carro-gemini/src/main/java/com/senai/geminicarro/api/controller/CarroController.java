package com.senai.geminicarro.api.controller;

	import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.senai.geminicarro.api.model.Carro;
import com.senai.geminicarro.api.service.CarroService;

import jakarta.validation.Valid;

	@RestController
	@RequestMapping("/api/carros")
	public class CarroController {

	    @Autowired
	    private CarroService carroService;

	    @GetMapping
	    public List<Carro> listar() {
	        return carroService.listarTodos();
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<Carro> buscarPorId(@PathVariable Long id) {
	        return carroService.buscarPorId(id)
	                .map(ResponseEntity::ok)
	                .orElse(ResponseEntity.notFound().build());
	    }

	    @PostMapping
	    public ResponseEntity<Carro> criar(@Valid @RequestBody Carro carro) {
	        Carro novoCarro = carroService.salvar(carro);
	        return ResponseEntity.status(HttpStatus.CREATED).body(novoCarro);
	    }

	    @PutMapping("/{id}")
	    public ResponseEntity<Carro> atualizar(@PathVariable Long id, @Valid @RequestBody Carro carro) {
	        Carro carroAtualizado = carroService.atualizar(id, carro);
	        if (carroAtualizado != null) {
	            return ResponseEntity.ok(carroAtualizado);
	        }
	        return ResponseEntity.notFound().build();
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> deletar(@PathVariable Long id) {
	        if (carroService.buscarPorId(id).isPresent()) {
	            carroService.deletar(id);
	            return ResponseEntity.noContent().build();
	        }
	        return ResponseEntity.notFound().build();
	    }
	}
