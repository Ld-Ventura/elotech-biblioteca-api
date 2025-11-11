package com.teste.elotech.modulos.emprestimo.service;

import com.teste.elotech.config.dto.PageRequest;
import com.teste.elotech.modulos.comum.enums.EStatusEmprestimo;
import com.teste.elotech.modulos.comum.exceptions.NotFoundException;
import com.teste.elotech.modulos.comum.exceptions.ValidacaoException;
import com.teste.elotech.modulos.emprestimo.dto.EmprestimoResponse;
import com.teste.elotech.modulos.emprestimo.model.Emprestimo;
import com.teste.elotech.modulos.emprestimo.repository.EmprestimoRepository;
import com.teste.elotech.modulos.livro.service.LivroService;
import com.teste.elotech.modulos.usuario.service.UsuarioService;
import lombok.SneakyThrows;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;

import java.util.List;
import java.util.Optional;

import static com.teste.elotech.modulos.comum.enums.EStatusEmprestimo.*;
import static com.teste.elotech.modulos.emprestimo.helper.EmprestimoHelper.*;
import static com.teste.elotech.modulos.livro.helper.LivroHelper.umLivro;
import static com.teste.elotech.modulos.usuario.helper.UsuairioHelper.umUsuario;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmprestimoServiceTest {

    @InjectMocks
    private EmprestimoService service;
    @Mock
    private UsuarioService usuarioService;
    @Mock
    private LivroService livroService;
    @Mock
    private EmprestimoRepository repository;

    @Test
    void validarSeUsuarioPossuiEmprestimosEmAberto_deveRetornarTrue_quandoUsuarioPossuirEmprestimosAbertos() {
        when(repository.existsByUsuarioIdAndStatusNot(1, ENTREGUE))
            .thenReturn(true);

        assertThat(service.validarSeUsuarioPossuiEmprestimosEmAberto(1))
            .isTrue();
    }

    @Test
    void validarSeUsuarioPossuiEmprestimosEmAberto_deveRetornarFalse_quandoUsuarioNaoPossuirEmprestimosAbertos() {
        when(repository.existsByUsuarioIdAndStatusNot(1, ENTREGUE))
            .thenReturn(false);

        assertThat(service.validarSeUsuarioPossuiEmprestimosEmAberto(1))
            .isFalse();
    }


    @Test
    void validarSeUsuarioPossuiEmprestimosAtrasados_deveRetornarTrue_quandoUsuarioPossuirEmprestimosAtrasados() {
        when(repository.existsByUsuarioIdAndStatus(1, EStatusEmprestimo.ATRASADO))
            .thenReturn(true);

        assertThat(service.validarSeUsuarioPossuiEmprestimosAtrasados(1))
            .isTrue();
    }

    @Test
    void validarSeUsuarioPossuiEmprestimosAtrasados_deveRetornarFalse_quandoUsuarioNaoPossuirEmprestimosAtrasados() {
        when(repository.existsByUsuarioIdAndStatus(1, EStatusEmprestimo.ATRASADO))
            .thenReturn(false);

        assertThat(service.validarSeUsuarioPossuiEmprestimosAtrasados(1))
            .isFalse();
    }

    @Test
    void salvarEmprestimo_devSalvarEmprestimo_quandoChamado() {
        var request = umEmprestimoRequest();
        var usuario = umUsuario();
        var livro = umLivro();
        var emprestimo = Emprestimo.of(usuario, livro);
        var emprestimoSalvo = emprestimo;
        emprestimoSalvo.setId(1);
        when(repository.existsByUsuarioIdAndStatus(1, EStatusEmprestimo.ATRASADO))
            .thenReturn(false);
        doNothing().when(livroService).validarSeLivroEmprestado(1);
        when(usuarioService.findById(1)).thenReturn(usuario);
        when(livroService.findById(1)).thenReturn(livro);
        when(repository.save(any(Emprestimo.class))).thenReturn(emprestimoSalvo);

        assertThat(service.salvarEmprestimo(request))
            .extracting(EmprestimoResponse::id, EmprestimoResponse::status)
            .containsExactly(1, ABERTO.getDescricao());

        verify(repository).existsByUsuarioIdAndStatus(1, EStatusEmprestimo.ATRASADO);
        verify(livroService).validarSeLivroEmprestado(1);
        verify(usuarioService).findById(1);
        verify(livroService).findById(1);
        verify(repository).save(any(Emprestimo.class));
    }

    @Test
    void salvarEmprestimo_naoDevSalvarEmprestimo_quandoUsuarioEmAtraso() {
        var request = umEmprestimoRequest();
        when(repository.existsByUsuarioIdAndStatus(1, EStatusEmprestimo.ATRASADO))
            .thenReturn(true);

        assertThatExceptionOfType(ValidacaoException.class)
            .isThrownBy(() -> service.salvarEmprestimo(request))
            .withMessage("Não é possível emprestar livros para Usuários com atrasos.");

        verify(repository).existsByUsuarioIdAndStatus(1, EStatusEmprestimo.ATRASADO);
        verify(livroService, never()).validarSeLivroEmprestado(any());
        verify(usuarioService, never()).findById(any());
        verify(livroService, never()).findById(any());
        verify(repository, never()).save(any());
    }

    @Test
    void salvarEmprestimo_naoDevSalvarEmprestimo_quandoLivroJaEmprestado() {
        var request = umEmprestimoRequest();
        when(repository.existsByUsuarioIdAndStatus(1, EStatusEmprestimo.ATRASADO))
            .thenReturn(false);

        doThrow(new ValidacaoException("Não é possível excluír ou emprestar livros com empréstimos em aberto."))
            .when(livroService).validarSeLivroEmprestado(1);

        assertThatExceptionOfType(ValidacaoException.class)
            .isThrownBy(() -> service.salvarEmprestimo(request))
            .withMessage("Não é possível excluír ou emprestar livros com empréstimos em aberto.");

        verify(repository).existsByUsuarioIdAndStatus(1, EStatusEmprestimo.ATRASADO);
        verify(livroService).validarSeLivroEmprestado(1);
        verify(usuarioService, never()).findById(any());
        verify(livroService, never()).findById(any());
        verify(repository, never()).save(any());
    }

    @Test
    void salvarEmprestimo_naoDevSalvarEmprestimo_quandoUsuarioNaoEncontrado() {
        var request = umEmprestimoRequest();
        when(repository.existsByUsuarioIdAndStatus(1, EStatusEmprestimo.ATRASADO))
            .thenReturn(false);
        doNothing().when(livroService).validarSeLivroEmprestado(1);
        when(usuarioService.findById(1))
            .thenThrow(new NotFoundException("Usuário não encontrado."));

        assertThatExceptionOfType(NotFoundException.class)
            .isThrownBy(() -> service.salvarEmprestimo(request))
            .withMessage("Usuário não encontrado.");

        verify(repository).existsByUsuarioIdAndStatus(1, EStatusEmprestimo.ATRASADO);
        verify(livroService).validarSeLivroEmprestado(1);
        verify(usuarioService).findById(1);
        verify(livroService, never()).findById(any());
        verify(repository, never()).save(any());
    }

    @Test
    void salvarEmprestimo_naoDevSalvarEmprestimo_quandoLivroNaoEncontrado() {
        var request = umEmprestimoRequest();
        var usuario = umUsuario();
        when(repository.existsByUsuarioIdAndStatus(1, EStatusEmprestimo.ATRASADO))
            .thenReturn(false);
        doNothing().when(livroService).validarSeLivroEmprestado(1);
        when(usuarioService.findById(1)).thenReturn(usuario);
        when(livroService.findById(1))
            .thenThrow(new NotFoundException("Livro não encontrado."));

        assertThatExceptionOfType(NotFoundException.class)
            .isThrownBy(() -> service.salvarEmprestimo(request))
            .withMessage("Livro não encontrado.");

        verify(repository).existsByUsuarioIdAndStatus(1, EStatusEmprestimo.ATRASADO);
        verify(livroService).validarSeLivroEmprestado(1);
        verify(usuarioService).findById(1);
        verify(livroService).findById(1);
        verify(repository, never()).save(any());
    }

    @Test
    void atualizar_deveAtualizarEmprestimo_quandoChamado() {
        var emprestimo = outroEmprestimo();
        when(repository.findById(2))
            .thenReturn(Optional.of(emprestimo));

        assertThat(emprestimo)
            .extracting(Emprestimo::getStatus)
            .isEqualTo(ATRASADO);

        service.atualizarEmprestimo(2);

        assertThat(emprestimo)
            .extracting(Emprestimo::getStatus)
            .isEqualTo(ENTREGUE);

        verify(repository).findById(2);
        verify(repository).save(emprestimo);
    }

    @Test
    @SneakyThrows
    void atualizar_naoDeveAtualizarEmprestimo_quandoJaDevolvido() {
        var emprestimo = umEmprestimo();
        when(repository.findById(1))
            .thenReturn(Optional.of(emprestimo));

        assertThatExceptionOfType(ValidacaoException.class)
            .isThrownBy(() -> service.atualizarEmprestimo(1))
            .withMessage("Esse empréstimo ja foi concluído anteriormente.");

        verify(repository).findById(1);
        verify(repository, never()).save(any());
    }

    @Test
    void atualizar_naoDeveAtualizarEmprestimo_quandoNaoEncontrado() {
        when(repository.findById(1))
            .thenReturn(Optional.empty());

        assertThatExceptionOfType(NotFoundException.class)
            .isThrownBy(() -> service.atualizarEmprestimo(1))
            .withMessage("Empréstimo não encontrado.");

        verify(repository).findById(1);
        verify(repository, never()).save(any());
    }

    @Test
    void listarTodos_deveListarTodosEmprestimos_quandoChamado() {
        var page = new PageRequest();
        var filtro = umEmprestimoFiltro();
        var emprestimos = List.of(umEmprestimo(), outroEmprestimo());

        when(repository.findEmprestimosPage(page, filtro.toPredicate()))
            .thenReturn(new PageImpl<>(EmprestimoResponse.of(emprestimos), page, emprestimos.size()));

        assertThat(service.listarTodos(page, filtro).getContent())
            .hasSize(2)
            .extracting(EmprestimoResponse::id)
            .containsExactly(1, 2);

        verify(repository).findEmprestimosPage(page, filtro.toPredicate());
    }

    @Test
    void verificarEmprestimosEmAtraso_() {
        var emprestimo = outroEmprestimoAberto();
        var listaEmprestimos = List.of(emprestimo);
        when(repository.findAllEmprestimosAtrasandoHoje())
            .thenReturn(listaEmprestimos);

        assertThat(emprestimo)
            .extracting(Emprestimo::getStatus)
            .isEqualTo(ABERTO);

        service.verificarEmprestimosEmAtraso();


        assertThat(emprestimo)
            .extracting(Emprestimo::getStatus)
            .isEqualTo(ATRASADO);

        verify(repository).findAllEmprestimosAtrasandoHoje();
        verify(repository).saveAll(listaEmprestimos);
    }
}