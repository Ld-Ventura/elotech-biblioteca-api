package com.teste.elotech.modulos.livro.service;

import com.teste.elotech.config.dto.PageRequest;
import com.teste.elotech.modulos.categoria.service.CategoriaService;
import com.teste.elotech.modulos.comum.exceptions.NotFoundException;
import com.teste.elotech.modulos.comum.exceptions.ValidacaoException;
import com.teste.elotech.modulos.livro.dto.LivroResponse;
import com.teste.elotech.modulos.livro.model.Livro;
import com.teste.elotech.modulos.livro.repository.LivroRepository;
import org.assertj.core.groups.Tuple;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import static com.teste.elotech.modulos.categoria.helper.CategoriaHelper.outraCategoria;
import static com.teste.elotech.modulos.categoria.helper.CategoriaHelper.umaCategoria;
import static com.teste.elotech.modulos.comum.enums.EStausLivro.DISPONIVEL;
import static com.teste.elotech.modulos.comum.enums.EStausLivro.INDISPONIVEL;
import static com.teste.elotech.modulos.comum.utils.StringUtils.localDateTimeToString;
import static com.teste.elotech.modulos.livro.helper.LivroHelper.*;
import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LivroServiceTest {

    @InjectMocks
    private LivroService service;
    @Mock
    private LivroRepository repository;
    @Mock
    private CategoriaService categoriaService;

    @Test
    void listarTodosLivros_deveRetornarPageDeLivros_quandoChamado() {
        var pageRequest = new PageRequest();
        var filtros = umLivroFiltro();
        var livroResponse = umLivroResponse();
        var page = new PageImpl<>(List.of(livroResponse));

        when(repository.findLivrosPage(pageRequest, filtros.toPredicate())).thenReturn(page);

        assertThat(service.listarTodosLivros(pageRequest, filtros))
            .hasSize(1)
            .extracting(LivroResponse::id,
                LivroResponse::titulo,
                LivroResponse::autor,
                LivroResponse::dataPublicacao,
                LivroResponse::categoriaNome,
                LivroResponse::status)
            .containsExactly(Tuple.tuple(
                1, "Clean Code", "Robert C. Martin", "01/08/2008", "Programação", "DISPONIVEL"));

        verify(repository).findLivrosPage(pageRequest, filtros.toPredicate());
    }

    @Test
    void salvarLivro_deveSalvarERetornarLivroResponse_quandoChamado() {
        var livroRequest = umLivroRequest();
        var categoria = umaCategoria();
        var livro = Livro.of(livroRequest, categoria, DISPONIVEL);

        when(categoriaService.findById(1)).thenReturn(categoria);
        when(repository.save(any(Livro.class))).thenReturn(livro);

        assertThat(service.salvarLivro(livroRequest))
            .extracting(LivroResponse::titulo,
                LivroResponse::autor,
                LivroResponse::dataPublicacao,
                LivroResponse::categoriaNome)
            .containsExactly("Clean Code", "Robert C. Martin", "01/08/2008", "Romance");

        verify(categoriaService).findById(1);
        verify(repository).save(any(Livro.class));
    }

    @Test
    void salvarLivro_deveLancarNotFoundException_quandoCategoriaNaoEncontrada() {
        var livroRequest = umLivroRequest();

        when(categoriaService.findById(1)).thenThrow(new NotFoundException("Categoria não encontrada."));

        assertThatThrownBy(() -> service.salvarLivro(livroRequest))
            .isInstanceOf(NotFoundException.class)
            .hasMessage("Categoria não encontrada.");

        verify(categoriaService).findById(1);
        verifyNoInteractions(repository);
    }

    @Test
    void getLivro_deveRetornarLivroResponse_quandoEncontrado() {
        var livro = umLivro();
        when(repository.findById(1)).thenReturn(Optional.of(livro));

        assertThat(service.getLivro(1))
            .extracting(LivroResponse::id,
                LivroResponse::titulo,
                LivroResponse::autor,
                LivroResponse::dataPublicacao)
            .containsExactly(1, "Clean Code", "Robert C. Martin", "01/08/2008");

        verify(repository).findById(1);
    }

    @Test
    void getLivro_deveLancarNotFoundException_quandoNaoEncontrado() {
        when(repository.findById(1)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getLivro(1))
            .isInstanceOf(NotFoundException.class)
            .hasMessage("Livro não encontrado.");

        verify(repository).findById(1);
    }

    @Test
    void atualizarLivro_deveAtualizarAndRetornarLivroResponse_quandoEncontrado() {
        var livro = umLivro();
        livro.setCategoria(outraCategoria());
        var request = outroLivroRequest();
        var categoria = outraCategoria();

        when(repository.findById(1)).thenReturn(Optional.of(livro));
        when(categoriaService.findById(2)).thenReturn(categoria);
        when(repository.save(any(Livro.class))).thenReturn(livro);

        assertThat(livro)
            .extracting(Livro::getId,
                Livro::getTitulo,
                Livro::getAutor)
            .containsExactly(
                1, "Clean Code", "Robert C. Martin");

        var result = service.atualizar(1, request);

        assertThat(result)
            .extracting(LivroResponse::id,
                LivroResponse::titulo,
                LivroResponse::autor,
                LivroResponse::dataPublicacao)
            .containsExactly(1, "Design Patterns", "Gang of Four", "31/10/1994");

        verify(repository).findById(1);
        verify(categoriaService).findById(2);
        verify(repository).save(livro);
    }

    @Test
    void atualizarLivro_deveLancarNotFoundException_quandoCategoriaEDiferenteENaoEncontrada() {
        var livro = umLivro();
        livro.setCategoria(outraCategoria());
        var request = outroLivroRequest();

        when(repository.findById(1)).thenReturn(Optional.of(livro));
        when(categoriaService.findById(2)).thenThrow(new NotFoundException("Categoria não encontrada."));

        assertThatThrownBy(() -> service.atualizar(1, request))
            .isInstanceOf(NotFoundException.class)
            .hasMessage("Categoria não encontrada.");

        verify(repository).findById(1);
        verify(categoriaService).findById(2);
        verifyNoMoreInteractions(repository);
    }

    @Test
    void atualizarLivro_deveLancarNotFoundException_quandoNaoEncontrado() {
        var request = outroLivroRequest();
        when(repository.findById(1)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.atualizar(1, request))
            .isInstanceOf(NotFoundException.class)
            .hasMessage("Livro não encontrado.");

        verify(repository).findById(1);
        verifyNoMoreInteractions(repository);
    }

    @Test
    void deletarLivro_deveDeletarLivro_quandoEncontrado() {
        var livro = umLivro();
        when(repository.findById(1)).thenReturn(Optional.of(livro));
        when(repository.existsByIdAndStatus(1, INDISPONIVEL)).thenReturn(false);

        assertThatCode(() -> service.deletar(1))
            .doesNotThrowAnyException();

        verify(repository).findById(1);
        verify(repository).existsByIdAndStatus(1, INDISPONIVEL);
        verify(repository).delete(livro);
    }

    @Test
    void deletarLivro_deveLancarNotFoundException_quandoLivroNaoEncontrado() {
        when(repository.findById(1)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.deletar(1))
            .isInstanceOf(NotFoundException.class)
            .hasMessage("Livro não encontrado.");

        verify(repository).findById(1);
        verify(repository, never()).delete(any());
    }

    @Test
    void deletarLivro_deveLancarValidacaoException_quandoLivroIndisponivel() {
        when(repository.existsByIdAndStatus(1, INDISPONIVEL)).thenReturn(true);

        assertThatThrownBy(() -> service.deletar(1))
            .isInstanceOf(ValidacaoException.class)
            .hasMessage("Não é possível excluír ou emprestar livros com empréstimos em aberto.");

        verify(repository).existsByIdAndStatus(1, INDISPONIVEL);
        verifyNoMoreInteractions(repository);
    }

    @Test
    void validarLivrosDentroDaCategoria_deveRetornarTrue_quandoExistirLivrosIndisponiveisNaCategoria() {
        var categoria = umaCategoria();
        when(repository.existsByStatusAndCategoria(INDISPONIVEL, categoria)).thenReturn(true);

        assertThat(service.validarLivrosDentroDaCategoria(categoria)).isTrue();

        verify(repository).existsByStatusAndCategoria(INDISPONIVEL, categoria);
    }

    @Test
    void buscarSugestaoLivroPorCategoria_deveRetornarMapDeSugestoes_quandoChamado() {
        var categoriaMaisVistaPorUsuario = Map.of(1, 1, 2, 1);
        var livros = List.of(umLivro(), outroLivro());
        livros.forEach(livro -> livro.setCategoria(umaCategoria()));
        List<Integer> categorias = List.of(1, 2);

        when(repository.findLivrosPorCategoria(anyList())).thenReturn(livros);

        var result = service.buscarSugestaoLivroPorCategoria(categoriaMaisVistaPorUsuario);

        assertThat(result)
            .hasSize(2)
            .containsKeys(1, 2)
            .containsValues("Design Patterns", "Design Patterns");

        verify(repository).findLivrosPorCategoria(anyList());
    }
}