package com.teste.elotech.modulos.livro.repository;

import com.querydsl.core.BooleanBuilder;
import com.teste.elotech.modulos.comum.enums.EStausLivro;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

public class LivroPredicateTest {

    private LivroPredicate predicate;

    @BeforeEach
    public void setup() {
        predicate = new LivroPredicate();
    }

    @Test
    void comAutor() {
        assertThat(predicate.comAutor("Autor").build().toString())
            .isEqualTo("containsIc(livro.autor,Autor)");
    }

    @Test
    void comAutorNull() {
        assertThat(predicate.comAutor(null).build().toString())
            .isEqualTo(new BooleanBuilder().toString());
    }

    @Test
    void comIsbn() {
        assertThat(predicate.comIsbn("1234567890123").build().toString())
            .isEqualTo("containsIc(livro.isbn,1234567890123)");
    }

    @Test
    void comIsbnNull() {
        assertThat(predicate.comIsbn(null).build().toString())
            .isEqualTo(new BooleanBuilder().toString());
    }

    @Test
    void comDataPublicacaoEntre() {
        var dataInicio = LocalDate.of(2023, 1, 1);
        var dataFim = LocalDate.of(2023, 12, 31);

        assertThat(predicate.comDataPublicacaoEntre(dataInicio, dataFim).build().toString())
            .isEqualTo("livro.dataPublicacao between 2023-12-31 and 2023-01-01");
    }

    @Test
    void comDataPublicacaoEntreNull() {
        assertThat(predicate.comDataPublicacaoEntre(null, null).build().toString())
            .isEqualTo(new BooleanBuilder().toString());
    }

    @Test
    void comStatus() {
        assertThat(predicate.comStatus(EStausLivro.DISPONIVEL).build().toString())
            .isEqualTo("livro.status = DISPONIVEL");
    }

    @Test
    void comStatusNull() {
        assertThat(predicate.comStatus(null).build().toString())
            .isEqualTo(new BooleanBuilder().toString());
    }

    @Test
    void comCategoria() {
        assertThat(predicate.comCategoria(1).build().toString())
            .isEqualTo("livro.categoria.id = 1");
    }

    @Test
    void comCategoriaNull() {
        assertThat(predicate.comCategoria(null).build().toString())
            .isEqualTo(new BooleanBuilder().toString());
    }
}