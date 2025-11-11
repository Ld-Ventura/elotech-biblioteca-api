package com.teste.elotech.modulos.livro.dto;

import com.teste.elotech.modulos.comum.enums.EStausLivro;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static com.teste.elotech.modulos.livro.helper.LivroHelper.umGoogleBooksResponse;
import static com.teste.elotech.modulos.livro.helper.LivroHelper.umLivro;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.tuple;

public class LivroResponseTest {

    @Test
    void of_deveCriarLivroResponse_quandoPassarLivro() {
        var livro = umLivro();

        var response = LivroResponse.of(livro);

        assertThat(response)
            .extracting(
                LivroResponse::id,
                LivroResponse::titulo,
                LivroResponse::autor,
                LivroResponse::isbn,
                LivroResponse::dataPublicacao,
                LivroResponse::status,
                LivroResponse::categoriaId
            )
            .containsExactly(
                1,
                "Clean Code",
                "Robert C. Martin",
                "9780132350884",
                "01/08/2008",
                EStausLivro.DISPONIVEL.getDescricao(),
                livro.getCategoria().getId()
            );
    }

    @Test
    void ofList_deveCriarListaDeLivroResponse_quandoPassarListaDeLivros() {
        var livros = List.of(umLivro());

        var response = LivroResponse.of(livros);

        assertThat(response)
            .hasSize(1)
            .extracting(
                LivroResponse::id,
                LivroResponse::titulo,
                LivroResponse::autor,
                LivroResponse::isbn,
                LivroResponse::dataPublicacao,
                LivroResponse::status,
                LivroResponse::categoriaId
            )
            .containsExactly(
                tuple(
                    1,
                    "Clean Code",
                    "Robert C. Martin",
                    "9780132350884",
                    "01/08/2008",
                    EStausLivro.DISPONIVEL.getDescricao(),
                    livros.get(0).getCategoria().getId()
                )
            );
    }

    @Test
    void of_deveCriarListaDeLivroResponse_quandoPassarGoogleBooksResponse() {
        var googleResponse = umGoogleBooksResponse();

        var response = LivroResponse.of(googleResponse);

        assertThat(response)
            .hasSize(1)
            .extracting(
                LivroResponse::id,
                LivroResponse::titulo,
                LivroResponse::autor,
                LivroResponse::isbn,
                LivroResponse::categoriaNome
            )
            .containsExactly(
                tuple(
                    null,
                    "Clean Code",
                    "Robert C. Martin",
                    "9780132350884",
                    "Programming"
                )
            );
    }
}