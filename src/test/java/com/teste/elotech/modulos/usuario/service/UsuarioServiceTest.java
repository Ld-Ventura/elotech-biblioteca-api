package com.teste.elotech.modulos.usuario.service;

import com.teste.elotech.config.dto.PageRequest;
import com.teste.elotech.modulos.comum.exceptions.NotFoundException;
import com.teste.elotech.modulos.comum.exceptions.ValidacaoException;
import com.teste.elotech.modulos.emprestimo.service.EmprestimoService;
import com.teste.elotech.modulos.usuario.dto.UsuarioResponse;
import com.teste.elotech.modulos.usuario.model.Usuario;
import com.teste.elotech.modulos.usuario.repository.UsuarioRepository;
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

import static com.teste.elotech.modulos.comum.utils.StringUtils.localDateTimeToString;
import static com.teste.elotech.modulos.usuario.helper.UsuairioHelper.*;
import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @InjectMocks
    private UsuarioService service;
    @Mock
    private UsuarioRepository repository;
    @Mock
    private EmprestimoService emprestimoService;

    @Test
    void listarTodosUsuarios_deveRetornarPageDeUsuariosSemRecomendacoes_quandoChamado() {
        var pageRequest = new PageRequest();
        var filtros = umUsuarioFiltro(false);
        var usuarioResponse = umUsuarioResponse();
        var page = new PageImpl<>(List.of(usuarioResponse));

        when(repository.findUsuariosPage(pageRequest, filtros.toPredicate())).thenReturn(page);

        assertThat(service.listarTodosUsuarios(pageRequest, filtros))
            .hasSize(1)
            .extracting(UsuarioResponse::id,
                UsuarioResponse::nome,
                UsuarioResponse::email,
                UsuarioResponse::dataCadastro,
                UsuarioResponse::telefone,
                usuario -> usuario.livroRecomendado().get())
            .containsExactly(Tuple.tuple(
                1, "Test User",
                "test@email.com",
                "23/04/2025",
                "4388885555",
                null));

        verifyNoInteractions(emprestimoService);
        verify(repository).findUsuariosPage(pageRequest, filtros.toPredicate());
    }

    @Test
    void listarTodosUsuarios_deveRetornarPageDeUsuariosComRecomendacoes_quandoChamado() {
        var pageRequest = new PageRequest();
        var filtros = umUsuarioFiltro(true);
        var usuarioResponse = umUsuarioResponse();
        var page = new PageImpl<>(List.of(usuarioResponse));

        when(repository.findUsuariosPage(pageRequest, filtros.toPredicate())).thenReturn(page);
        when(emprestimoService.buscarCategoriaMaisFrequente(List.of(1)))
            .thenReturn(Map.of(1, "Livro Recomendado"));

        assertThat(service.listarTodosUsuarios(pageRequest, filtros))
            .hasSize(1)
            .extracting(UsuarioResponse::id,
                UsuarioResponse::nome,
                UsuarioResponse::email,
                UsuarioResponse::dataCadastro,
                UsuarioResponse::telefone,
                usuario -> usuario.livroRecomendado().get())
            .containsExactly(Tuple.tuple(
                1, "Test User",
                "test@email.com",
                "23/04/2025",
                "4388885555",
                "Livro Recomendado"));

        verify(emprestimoService).buscarCategoriaMaisFrequente(List.of(1));
        verify(repository).findUsuariosPage(pageRequest, filtros.toPredicate());
    }


    @Test
    void salvarUsuario_deveSalvarAndRetornarUsuarioResponse_quandoChamado() {
        var usuarioRequest = umUsuarioRequest();
        var usuario = Usuario.of(usuarioRequest);

        when(repository.save(any(Usuario.class))).thenReturn(usuario);

        assertThat(service.salvarUsuario(usuarioRequest))
            .extracting(UsuarioResponse::nome,
                UsuarioResponse::email,
                UsuarioResponse::dataCadastro,
                UsuarioResponse::telefone,
                usuario1 -> usuario1.livroRecomendado().get())
            .containsExactly("Usuario Um",
                "test@email.com",
                localDateTimeToString(usuario.getDataCadastro()),
                "44999999999",
                null);

        verify(repository).save(any(Usuario.class));
    }

    @Test
    void getUsuario_deveRetornarUsuarioResponse_quandoEncontrado() {
        var usuario = umUsuario();
        when(repository.findById(1)).thenReturn(Optional.of(usuario));

        assertThat(service.getUsuario(1))
            .extracting(UsuarioResponse::id,
                UsuarioResponse::nome,
                UsuarioResponse::email,
                UsuarioResponse::dataCadastro,
                UsuarioResponse::telefone,
                usuario1 -> usuario1.livroRecomendado().get())
            .containsExactly(1,
                "Usuario Um",
                "test@email.com",
                localDateTimeToString(usuario.getDataCadastro()),
                "44999999999",
                null);

        verify(repository).findById(1);
    }

    @Test
    void getUsuario_deveLancarNotFoundException_quandoNaoEncontrado() {
        when(repository.findById(1)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getUsuario(1))
            .isInstanceOf(NotFoundException.class)
            .hasMessage("Usuario não encontrado.");

        verify(repository).findById(1);
    }

    @Test
    void atualizarUsuario_deveAtualizarERetornarUsuarioResponse_quandoEncontrado() {
        var usuario = umUsuario();
        var request = outroUsuarioRequest();

        when(repository.findById(1)).thenReturn(Optional.of(usuario));
        when(repository.save(any(Usuario.class))).thenReturn(usuario);

        assertThat(service.atualizarUsuario(1, request))
            .extracting(UsuarioResponse::id,
                UsuarioResponse::nome,
                UsuarioResponse::email,
                UsuarioResponse::dataCadastro,
                UsuarioResponse::telefone,
                usuario1 -> usuario1.livroRecomendado().get())
            .containsExactly(1,
                "Usuario Dois",
                "testdois@email.com",
                localDateTimeToString(usuario.getDataCadastro()),
                "4388885555",
                null);

        verify(repository).findById(1);
        verify(repository).save(usuario);
    }

    @Test
    void atualizarUsuario_deveLancarNotFoundException_quandoNaoEncontrado() {
        var request = outroUsuarioRequest();
        when(repository.findById(1)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.atualizarUsuario(1, request))
            .isInstanceOf(NotFoundException.class)
            .hasMessage("Usuario não encontrado.");

        verify(repository).findById(1);
        verifyNoMoreInteractions(repository);
    }


    @Test
    void deletarUsuario_deveDeletarUsuario_quandoEncontrado() {
        var usuario = umUsuario();
        when(repository.findById(1)).thenReturn(Optional.of(usuario));
        when(emprestimoService.validarSeUsuarioPossuiEmprestimosEmAberto(1)).thenReturn(false);

        assertThatCode(() -> service.deletarUsuario(1))
            .doesNotThrowAnyException();

        verify(repository).findById(1);
        verify(repository).delete(usuario);
        verify(emprestimoService).validarSeUsuarioPossuiEmprestimosEmAberto(1);
    }

    @Test
    void deletarUsuario_deveLancarValidacaoException_quandoUsuarioPossuiEmprestimosEmAberto() {
        var usuario = umUsuario();
        when(emprestimoService.validarSeUsuarioPossuiEmprestimosEmAberto(1)).thenReturn(true);

        assertThatThrownBy(() -> service.deletarUsuario(1))
            .isInstanceOf(ValidacaoException.class)
            .hasMessage("Não é possível excluir usuários com empréstimos em aberto.");

        verify(emprestimoService).validarSeUsuarioPossuiEmprestimosEmAberto(1);
        verifyNoInteractions(repository);
    }

    @Test
    void deletarUsuario_deveLancarNotFoundException_quandoUserNaoEncontrado() {
        when(emprestimoService.validarSeUsuarioPossuiEmprestimosEmAberto(1)).thenReturn(false);
        when(repository.findById(1)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.deletarUsuario(1))
            .isInstanceOf(NotFoundException.class)
            .hasMessage("Usuario não encontrado.");

        verify(repository).findById(1);
        verifyNoMoreInteractions(repository);
    }
}