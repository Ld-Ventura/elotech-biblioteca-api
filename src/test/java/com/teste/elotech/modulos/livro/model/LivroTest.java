package com.teste.elotech.modulos.livro.model;

import com.teste.elotech.modulos.categoria.model.Categoria;
import com.teste.elotech.modulos.comum.enums.EStausLivro;
import com.teste.elotech.modulos.livro.dto.LivroRequest;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static com.teste.elotech.modulos.categoria.helper.CategoriaHelper.umaCategoria;
import static com.teste.elotech.modulos.livro.helper.LivroHelper.*;
import static org.assertj.core.api.Assertions.assertThat;

class LivroTest {

    @Test
    void of_deveCriarLivro_quandoUsarMetodoOf() {
        var livroRequest = umLivroRequest();
        var categoria = umaCategoria();

        assertThat(Livro.of(livroRequest, categoria, EStausLivro.DISPONIVEL))
            .extracting(
                Livro::getTitulo,
                Livro::getAutor,
                Livro::getIsbn,
                Livro::getDataPublicacao,
                Livro::getStatus,
                Livro::getCategoria
            )
            .containsExactly(
                "Clean Code",
                "Robert C. Martin",
                "9780132350884",
                LocalDate.of(2008, 8, 1),
                EStausLivro.DISPONIVEL,
                categoria
            );
    }

    @Test
    void atualizar_deveAtualizarLivro_quandoChamarMetodoAtualizar() {
        var livro = umLivro();
;

        assertThat(livro)
            .extracting(
                Livro::getTitulo,
                Livro::getAutor,
                Livro::getIsbn,
                Livro::getDataPublicacao
            )
            .containsExactly(
                "Clean Code",
                "Robert C. Martin",
                "9780132350884",
                LocalDate.of(2008, 8, 1)
            );

        livro.atualizar(outroLivroRequest());

        assertThat(livro)
            .extracting(
                Livro::getTitulo,
                Livro::getAutor,
                Livro::getIsbn,
                Livro::getDataPublicacao
            )
            .containsExactly(
                "Design Patterns",
                "Gang of Four",
                "9780201633610",
                LocalDate.of(1994, 10, 31)
            );
    }

}