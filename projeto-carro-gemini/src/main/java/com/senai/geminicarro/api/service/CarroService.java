package com.senai.geminicarro.api.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.senai.geminicarro.api.model.Carro;
import com.senai.geminicarro.api.repository.CarroRepository;

@Service
public class CarroService {

	@Autowired
	private CarroRepository carroRepository;

	public List<Carro> listarTodos() {
		return carroRepository.findAll();
	}

	public Optional<Carro> buscarPorId(Long id) {
		return carroRepository.findById(id);
	}

	public Carro salvar(Carro carro) {
		return carroRepository.save(carro);
	}

	public void deletar(Long id) {
		carroRepository.deleteById(id);
	}

	public Carro atualizar(Long id, Carro carroAtualizado) {
		return carroRepository.findById(id).map(carro -> {
			carro.setModelo(carroAtualizado.getModelo());
			carro.setMarca(carroAtualizado.getMarca());
			carro.setAno(carroAtualizado.getAno());
			return carroRepository.save(carro);
		}).orElse(null);
	}

}
