package com.teste.elotech.modulos.livro.repository;

import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQueryFactory;
import com.teste.elotech.modulos.livro.dto.LivroResponse;
import com.teste.elotech.modulos.livro.model.Livro;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.List;

import static com.teste.elotech.modulos.livro.model.QLivro.livro;

@RequiredArgsConstructor
public class LivroRepositoryImpl implements LivroRepositoryCustom {

    private final EntityManager entityManager;

    @Override
    public Page<LivroResponse> findLivrosPage(Pageable pageRequest, BooleanBuilder predicate) {
        var livros = new JPAQueryFactory(entityManager)
            .selectFrom(livro)
            .where(predicate)
            .offset(pageRequest.getOffset())
            .limit(pageRequest.getPageSize())
            .orderBy(livro.id.desc())
            .fetch();
        var response = LivroResponse.of(livros);
        return new PageImpl<>(response, pageRequest, response.size());
    }

    @Override
    public List<Livro> findLivrosPorCategoria(List<Integer> categoriasId) {
        return new JPAQueryFactory(entityManager)
            .selectFrom(livro)
            .where(livro.categoria.id.in(categoriasId))
            .fetch();
    }
}
