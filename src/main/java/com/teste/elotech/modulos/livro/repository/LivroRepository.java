package com.teste.elotech.modulos.livro.repository;

import com.teste.elotech.modulos.categoria.model.Categoria;
import com.teste.elotech.modulos.comum.enums.EStausLivro;
import com.teste.elotech.modulos.livro.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<Livro, Integer>, LivroRepositoryCustom {

    boolean existsByIdAndStatus(Integer id, EStausLivro status);

    boolean existsByStatusAndCategoria(EStausLivro status, Categoria categoria);
}
