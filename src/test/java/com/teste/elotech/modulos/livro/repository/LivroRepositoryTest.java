package com.teste.elotech.modulos.livro.repository;

import com.querydsl.core.BooleanBuilder;
import com.teste.elotech.modulos.livro.dto.LivroResponse;
import com.teste.elotech.modulos.livro.model.Livro;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;

import static com.teste.elotech.modulos.categoria.helper.CategoriaHelper.umaCategoria;
import static com.teste.elotech.modulos.comum.enums.EStausLivro.DISPONIVEL;
import static com.teste.elotech.modulos.comum.enums.EStausLivro.INDISPONIVEL;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.tuple;

@Sql(scripts = {
    "classpath:/scripts/initialData.sql"})
@DataJpaTest
@ActiveProfiles("test")
public class LivroRepositoryTest {

    @Autowired
    private LivroRepository livroRepository;

    @Test
    void findLivrosPage_deveRetornarLivrosPage_quandoChamadoComFiltroLimpo() {
        var pageRequest = PageRequest.of(0, 10);
        var predicate = new BooleanBuilder();

        assertThat(livroRepository.findLivrosPage(pageRequest, predicate).getContent())
            .hasSize(6)
            .extracting(LivroResponse::id, LivroResponse::titulo, LivroResponse::autor,
                LivroResponse::isbn, LivroResponse::dataPublicacao, LivroResponse::status)
            .containsExactly(
                tuple(6, "Neuromancer", "William Gibson", "9788531901724", "01/07/1984", DISPONIVEL.getDescricao()),
                tuple(5, "Sapiens: Uma Breve História da Humanidade", "Yuval Noah Harari", "9788535925055", "01/01/2011", DISPONIVEL.getDescricao()),
                tuple(4, "A Garota do Trem", "Paula Hawkins", "9788551000010", "13/01/2015", DISPONIVEL.getDescricao()),
                tuple(3, "Orgulho e Preconceito", "Jane Austen", "9788537807890", "28/01/1813", INDISPONIVEL.getDescricao()),
                tuple(2, "O Senhor dos Anéis: A Sociedade do Anel", "J.R.R. Tolkien", "9788599296036", "29/07/1954", DISPONIVEL.getDescricao()),
                tuple(1, "Duna", "Frank Herbert", "9788576570138", "01/08/1965", DISPONIVEL.getDescricao())
            );
    }

    @Test
    void findLivrosPorCategoria_deveRetornarLivrosPorCategoria_quandoChamadoComCategoriaExistente() {
        assertThat(livroRepository.findLivrosPorCategoria(List.of(1, 2)))
            .hasSize(3)
            .extracting(Livro::getId, Livro::getTitulo, livro -> livro.getCategoria().getId())
            .containsExactly(
                tuple(1, "Duna", 1),
                tuple(6, "Neuromancer", 1),
                tuple(2, "O Senhor dos Anéis: A Sociedade do Anel", 2)
            );
    }

    @Test
    void existsByIdAndStatus_deveRetornarTrue_quandoLivroExistirEStatusForDisponivel() {
        var result = livroRepository.existsByIdAndStatus(1, DISPONIVEL);
        assertThat(result).isTrue();
    }

    @Test
    void existsByIdAndStatus_deveRetornarFalse_quandoLivroNaoExistirEStatusForDisponivel() {
        var result = livroRepository.existsByIdAndStatus(9999, DISPONIVEL);
        assertThat(result).isFalse();
    }

    @Test
    void existsByStatusAndCategoria_deveRetornarTrue_quandoLivroExistirEStatusForDisponivel() {
        var categoria = umaCategoria();

        var result = livroRepository.existsByStatusAndCategoria(DISPONIVEL, categoria);

        assertThat(result).isTrue();
    }

    @Test
    void existsByStatusAndCategoria_deveRetornarFalse_quandoNaoLivroExistirEStatusForDisponivel() {
        var categoria = umaCategoria();

        var result = livroRepository.existsByStatusAndCategoria(INDISPONIVEL, categoria);

        assertThat(result).isFalse();
    }
}
