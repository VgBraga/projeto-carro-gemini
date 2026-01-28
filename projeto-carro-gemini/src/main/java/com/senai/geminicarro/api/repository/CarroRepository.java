package com.senai.geminicarro.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.senai.geminicarro.api.model.Carro;

@Repository
public interface CarroRepository extends JpaRepository<Carro, Long> {
}
