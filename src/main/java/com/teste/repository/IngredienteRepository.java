package com.teste.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.teste.model.Ingredientes;

public interface IngredienteRepository extends JpaRepository<Ingredientes, Long>{

}
