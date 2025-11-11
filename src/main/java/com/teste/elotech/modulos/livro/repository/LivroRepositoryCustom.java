package com.teste.elotech.modulos.livro.repository;

import com.querydsl.core.BooleanBuilder;
import com.teste.elotech.modulos.livro.dto.LivroResponse;
import com.teste.elotech.modulos.livro.model.Livro;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface LivroRepositoryCustom {

    Page<LivroResponse> findLivrosPage(Pageable pageRequest, BooleanBuilder filtros);

    List<Livro> findLivrosPorCategoria(List<Integer> categoriasId);
}
