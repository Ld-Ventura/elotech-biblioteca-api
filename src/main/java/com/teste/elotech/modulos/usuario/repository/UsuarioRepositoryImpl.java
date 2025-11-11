package com.teste.elotech.modulos.usuario.repository;

import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQueryFactory;
import com.teste.elotech.config.dto.PageRequest;
import com.teste.elotech.modulos.usuario.dto.UsuarioResponse;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

import static com.teste.elotech.modulos.usuario.model.QUsuario.usuario;

@RequiredArgsConstructor
public class UsuarioRepositoryImpl implements UsuarioRepositoryCustom {

    private final EntityManager entityManager;

    @Override
    public Page<UsuarioResponse> findUsuariosPage(PageRequest pageRequest, BooleanBuilder predicate) {

        var usuarios = new JPAQueryFactory(entityManager)
            .selectFrom(usuario)
            .where(predicate)
            .offset(pageRequest.getOffset())
            .limit(pageRequest.getPageSize())
            .orderBy(usuario.id.desc())
            .fetch();
        var response = UsuarioResponse.of(usuarios);
        return new PageImpl<>(response, pageRequest, response.size());
    }
}
