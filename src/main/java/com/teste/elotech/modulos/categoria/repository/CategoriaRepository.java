package com.teste.elotech.modulos.categoria.repository;

import com.teste.elotech.modulos.categoria.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer>{

    boolean existsByNomeIgnoreCase(String nome);
}
