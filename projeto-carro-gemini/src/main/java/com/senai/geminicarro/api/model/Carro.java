package com.senai.geminicarro.api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "carros")
public class Carro {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message = "O modelo é obrigatório")
	private String modelo;

	@NotBlank(message = "A marca é obrigatória")
	private String marca;

	@NotNull(message = "O ano é obrigatório")
	private Integer ano;

	// 1. Construtor Vazio (Obrigatório JPA)
	public Carro() {
	}

	// 2. Construtor com Atributos
	public Carro(String modelo, String marca, Integer ano) {
		this.modelo = modelo;
		this.marca = marca;
		this.ano = ano;
	}

	// Getters e Setters
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public Integer getAno() {
		return ano;
	}

	public void setAno(Integer ano) {
		this.ano = ano;
	}
}
