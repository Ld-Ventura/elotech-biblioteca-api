package com.teste.elotech.modulos.categoria.service;

import com.teste.elotech.modulos.categoria.dto.CategoriaResponse;
import com.teste.elotech.modulos.categoria.model.Categoria;
import com.teste.elotech.modulos.categoria.repository.CategoriaRepository;
import com.teste.elotech.modulos.comum.exceptions.NotFoundException;
import com.teste.elotech.modulos.comum.exceptions.ValidacaoException;
import com.teste.elotech.modulos.livro.service.LivroService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static com.teste.elotech.modulos.categoria.helper.CategoriaHelper.*;
import static org.assertj.core.api.Assertions.*;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CategoriaServiceTest {

    @InjectMocks
    private CategoriaService service;
    @Mock
    private CategoriaRepository categoriaRepository;
    @Mock
    private LivroService livroService;

    @Test
    void findById_deveRetornarCategoria_quandoChamado() {
        var categoria = umaCategoria();
        when(categoriaRepository.findById(1))
            .thenReturn(Optional.of(categoria));

        assertThat(service.findById(1))
            .isNotNull()
            .extracting(Categoria::getId, Categoria::getNome)
            .containsExactly(1, "Romance");

        verify(categoriaRepository).findById(1);
    }

    @Test
    void findById_deveLancarNotFoundException_quandoCategoriaNaoEncontrada() {
        when(categoriaRepository.findById(1))
            .thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.findById(1))
            .isInstanceOf(NotFoundException.class)
            .hasMessage("Categoria não encontrada.");

        verify(categoriaRepository).findById(1);
    }

    @Test
    void listarTodasCategorias_deveListarCategorias_quandoChamado() {
        var categorias = List.of(umaCategoria(), outraCategoria());
        when(categoriaRepository.findAll())
            .thenReturn(categorias);

        assertThat(service.listarTodasCategorias())
            .hasSize(2)
            .extracting(CategoriaResponse::id, CategoriaResponse::nome)
            .containsExactly(tuple(1, "Romance"), tuple(2, "Terror"));

        verify(categoriaRepository).findAll();
    }

    @Test
    void listarTodasCategorias_naoDeveListarCategorias_quandoListaVazia() {
        when(categoriaRepository.findAll())
            .thenReturn(List.of());

        assertThat(service.listarTodasCategorias())
            .isEmpty();

        verify(categoriaRepository).findAll();
    }

    @Test
    void salvarCategoria_deveSalvarCategoria_quandoChamado() {
        var request = umaCategoriaRequest();
        var categoria = umaCategoria();
        when(categoriaRepository.existsByNomeIgnoreCase(request.nome()))
            .thenReturn(false);
        when(categoriaRepository.save(Categoria.of(request.nome())))
            .thenReturn(categoria);

        assertThat(service.salvarCategoria(request))
            .extracting(CategoriaResponse::id, CategoriaResponse::nome)
            .containsExactly(1, "Romance");

        verify(categoriaRepository).existsByNomeIgnoreCase(request.nome());
        verify(categoriaRepository).save(Categoria.of(request.nome()));
    }

    @Test
    void salvarCategoria_deveLancarValidacaoException_quandoCategoriaDuplicada() {
        var request = umaCategoriaRequest();
        when(categoriaRepository.existsByNomeIgnoreCase(request.nome()))
            .thenReturn(true);

        assertThatThrownBy(() -> service.salvarCategoria(request))
            .isInstanceOf(ValidacaoException.class)
            .hasMessage("Categoria já cadastrada.");

        verify(categoriaRepository).existsByNomeIgnoreCase(request.nome());
        verify(categoriaRepository, never()).save(any());
    }

    @Test
    void getCategoria_deveReornarCategoria_quandoChamado() {
        var categoria = umaCategoria();
        when(categoriaRepository.findById(1))
            .thenReturn(Optional.of(categoria));

        assertThat(service.getCategoria(1))
            .extracting(CategoriaResponse::id, CategoriaResponse::nome)
            .containsExactly(1, "Romance");
        verify(categoriaRepository).findById(1);
    }

    @Test
    void getCategoria_deveLancarNotFoundException_quandoCategoriaNaoEncontrada() {
        when(categoriaRepository.findById(1))
            .thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getCategoria(1))
            .isInstanceOf(NotFoundException.class)
            .hasMessage("Categoria não encontrada.");

        verify(categoriaRepository).findById(1);
    }

    @Test
    void atualizar_deveAtualizarCategoria_quandoChamado() {
        var categoria = umaCategoria();
        var request = outraCategoriaRequest();
        when(categoriaRepository.existsByNomeIgnoreCase(request.nome()))
            .thenReturn(false);
        when(categoriaRepository.findById(1))
            .thenReturn(Optional.of(categoria));
        when(categoriaRepository.save(categoria))
            .thenReturn(categoria);

        assertThat(categoria.getNome()).isEqualTo("Romance");

        assertThat(service.atualizar(1, request))
            .extracting(CategoriaResponse::id, CategoriaResponse::nome)
            .containsExactly(1, "Terror");

        verify(categoriaRepository).findById(1);
        verify(categoriaRepository).save(categoria);
        verify(categoriaRepository).existsByNomeIgnoreCase(request.nome());
    }

    @Test
    void atualizar_deveLancarValidacaoException_quandoCategoriaDuplicada() {
        var categoria = umaCategoria();
        var request = outraCategoriaRequest();
        when(categoriaRepository.existsByNomeIgnoreCase(request.nome()))
            .thenReturn(true);

        assertThatThrownBy(() -> service.atualizar(1, request))
            .isInstanceOf(ValidacaoException.class)
            .hasMessage("Categoria já cadastrada.");

        verify(categoriaRepository, never()).findById(anyInt());
        verify(categoriaRepository, never()).save(any());
        verify(categoriaRepository).existsByNomeIgnoreCase(request.nome());
    }

    @Test
    void atualizar_deveLancarNotFoundException_quandoCategoriaNaoEncontrada() {
        var request = outraCategoriaRequest();
        when(categoriaRepository.existsByNomeIgnoreCase(request.nome()))
            .thenReturn(false);
        when(categoriaRepository.findById(1))
            .thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.atualizar(1, request))
            .isInstanceOf(NotFoundException.class)
            .hasMessage("Categoria não encontrada.");

        verify(categoriaRepository).existsByNomeIgnoreCase(request.nome());
        verify(categoriaRepository).findById(1);
        verify(categoriaRepository, never()).save(any());
    }

    @Test
    void deletar_deveDeletarCategoria_quandoChamado() {
        var categoria = umaCategoria();
        when(categoriaRepository.findById(1))
            .thenReturn(Optional.of(categoria));
        when(livroService.validarLivrosDentroDaCategoria(categoria))
            .thenReturn(false);

        assertThatCode(() -> service.deletar(1))
            .doesNotThrowAnyException();

        verify(categoriaRepository).findById(1);
        verify(livroService).validarLivrosDentroDaCategoria(categoria);
        verify(categoriaRepository).delete(categoria);
    }

    @Test
    void deletar_deveLancarValidacaoException_quandoExistemLivrosComEmprestimosEmAberto() {
        var categoria = umaCategoria();
        when(categoriaRepository.findById(1))
            .thenReturn(Optional.of(categoria));
        when(livroService.validarLivrosDentroDaCategoria(categoria))
            .thenReturn(true);

        assertThatThrownBy(() -> service.deletar(1))
            .isInstanceOf(ValidacaoException.class)
            .hasMessage("Não é possivel excluir uma categoria que possua livros com empréstimos em aberto.");

        verify(categoriaRepository).findById(1);
        verify(livroService).validarLivrosDentroDaCategoria(categoria);
        verify(categoriaRepository, never()).delete(any());
    }

    @Test
    void deletar_deveLancarNotFoundException_quandoCategoriaNaoEncontrada() {
        when(categoriaRepository.findById(1))
            .thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.deletar(1))
            .isInstanceOf(NotFoundException.class)
            .hasMessage("Categoria não encontrada.");

        verify(categoriaRepository).findById(1);
        verify(livroService, never()).validarLivrosDentroDaCategoria(any());
        verify(categoriaRepository, never()).delete(any());
    }
}