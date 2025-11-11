package com.teste.elotech.modulos.usuario.repository;

import com.querydsl.core.BooleanBuilder;
import com.teste.elotech.config.dto.PageRequest;
import com.teste.elotech.modulos.usuario.dto.UsuarioResponse;
import org.springframework.data.domain.Page;

public interface UsuarioRepositoryCustom {

    Page<UsuarioResponse> findUsuariosPage(PageRequest pageRequest, BooleanBuilder predicate);
}
