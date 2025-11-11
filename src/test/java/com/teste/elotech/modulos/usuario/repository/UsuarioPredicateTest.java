package com.teste.elotech.modulos.usuario.repository;

import com.querydsl.core.BooleanBuilder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;

class UsuarioPredicateTest {

    private UsuarioPredicate predicate;

    @BeforeEach
    public void setUp() {
        predicate = new UsuarioPredicate();
    }

    @Test
    void comNome() {
        assertThat(predicate.comNome("Test User").build().toString())
            .isEqualTo("containsIc(usuario.nome,Test User)");
    }

    @Test
    void comNomeNull() {
        assertThat(predicate.comNome(null).build().toString())
            .isEqualTo(new BooleanBuilder().toString());
    }

    @Test
    void comEmail() {
        assertThat(predicate.comEmail("test@email.com").build().toString())
            .isEqualTo("containsIc(usuario.email,test@email.com)");
    }

    @Test
    void comEmailNull() {
        assertThat(predicate.comEmail(null).build().toString())
            .isEqualTo(new BooleanBuilder().toString());
    }

    @Test
    void comDataCadastroEntre() {
        var dataInicial = LocalDate.of(2025, 1, 1);
        var dataFinal = LocalDate.of(2025, 12, 31);

        assertThat(predicate.comDataCadastroEntre(dataInicial, dataFinal).build().toString())
            .isEqualTo("usuario.dataCadastro between 2025-12-31T00:00 and 2025-01-01T23:59:59.999999999");
    }

    @Test
    void comDataCadastroEntreNull() {
        assertThat(predicate.comDataCadastroEntre(null, null).build().toString())
            .isEqualTo(new BooleanBuilder().toString());
    }
}