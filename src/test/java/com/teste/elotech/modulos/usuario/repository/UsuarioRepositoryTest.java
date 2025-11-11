package com.teste.elotech.modulos.usuario.repository;

import com.querydsl.core.BooleanBuilder;
import com.teste.elotech.config.dto.PageRequest;
import com.teste.elotech.modulos.usuario.dto.UsuarioFiltros;
import com.teste.elotech.modulos.usuario.dto.UsuarioResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

@Sql(scripts = {
    "classpath:/scripts/initialData.sql"})
@DataJpaTest
@ActiveProfiles("test")
class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    void findUsuariosPage_deveRetornarPaginaDeTodosUsuarios_quandoChamadoComFiltroLimpo() {
        var pageRequest = new PageRequest();
        var predicate = new BooleanBuilder();

        var result = usuarioRepository.findUsuariosPage(pageRequest, predicate);

        assertThat(result.getContent())
            .hasSize(3)
            .extracting(
                UsuarioResponse::id,
                UsuarioResponse::nome
            )
            .containsExactly(
                tuple(3, "Carla Oliveira"),
                tuple(2, "Bruno Costa"),
                tuple(1, "Alice Silva")
            );
    }

    @Test
    void findUsuariosPage_naoDeveRetornarUsuarios_quandoNenhumUsuarioExistirComFiltro() {
        var pageRequest = new PageRequest();
        var filtros = new UsuarioFiltros("nome nao existente",
            "email@naoexistente.com",
            LocalDate.now(),
            LocalDate.now().plusDays(5),
            false);

        assertThat(usuarioRepository.findUsuariosPage(pageRequest, filtros.toPredicate()).getContent())
            .isEmpty();
    }
}