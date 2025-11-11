package com.teste.elotech.modulos.usuario.controller;

import com.teste.elotech.config.dto.PageRequest;
import com.teste.elotech.modulos.comum.exceptions.NotFoundException;
import com.teste.elotech.modulos.comum.exceptions.ValidacaoException;
import com.teste.elotech.modulos.usuario.service.UsuarioService;
import lombok.SneakyThrows;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static com.teste.elotech.modulos.usuario.helper.UsuairioHelper.umUsuarioFiltro;
import static com.teste.elotech.modulos.usuario.helper.UsuairioHelper.umUsuarioRequest;
import static comum.TestsHelper.convertObjectToJsonBytes;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UsuarioController.class)
class UsuarioControllerTest {

    private static final String API_URL = "/api/usuario/";

    @Autowired
    private MockMvc mockMvc;
    @MockitoBean
    private UsuarioService service;

    @Test
    @SneakyThrows
    void listarTodosUsuarios_deveRetornarLista_quandoChamado() {
        var filtros = umUsuarioFiltro(false);

        mockMvc.perform(get(API_URL + "listar-todos")
                .param("page", "0")
                .param("size", "10")
                .param("buscarRecomendacoes", String.valueOf(filtros.buscarRecomendacoes())))
            .andExpect(status().isOk());

        verify(service).listarTodosUsuarios(any(PageRequest.class), any(filtros.getClass()));
    }

    @Test
    @SneakyThrows
    void getUsuario_deveRetornarUsuario_quandoExistir() {
        mockMvc.perform(get(API_URL + "buscar-usuario")
                .param("id", "1"))
            .andExpect(status().isOk());

        verify(service).getUsuario(1);
    }

    @Test
    @SneakyThrows
    void salvarUsuario_deveSalvarNovoUsuario_quandoChamado() {
        var request = umUsuarioRequest();
        mockMvc.perform(post(API_URL + "salvar-usuario")
                .contentType(MediaType.APPLICATION_JSON)
                .content(convertObjectToJsonBytes(request)))
            .andExpect(status().isCreated());

        verify(service).salvarUsuario(request);
    }

    @Test
    @SneakyThrows
    void getUsuario_deveRetornarNotFound_quandoNaoExistir() {
        when(service.getUsuario(1)).thenThrow(new NotFoundException("Usuário não encontrado."));

        mockMvc.perform(get(API_URL + "buscar-usuario")
                .param("id", "1"))
            .andExpect(status().isNotFound());

        verify(service).getUsuario(1);
    }

    @Test
    @SneakyThrows
    void atualizarUsuario_deveAtualizarUsuario_quandoExistir() {
        var request = umUsuarioRequest();

        mockMvc.perform(post(API_URL + "atualizar/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(convertObjectToJsonBytes(request)))
            .andExpect(status().isOk());

        verify(service).atualizarUsuario(1, request);
    }

    @Test
    @SneakyThrows
    void atualizarUsuario_deveRetornarNotFound_quandoNaoExistir() {
        var request = umUsuarioRequest();
        when(service.atualizarUsuario(1, request)).thenThrow(new NotFoundException("Usuário não encontrado."));

        mockMvc.perform(post(API_URL + "atualizar/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(convertObjectToJsonBytes(request)))
            .andExpect(status().isNotFound());

        verify(service).atualizarUsuario(1, request);
    }

    @Test
    @SneakyThrows
    void deletarUsuario_deveDeletarUsuario_quandoExistir() {
        mockMvc.perform(delete(API_URL + "deletar/1"))
            .andExpect(status().isNoContent());

        verify(service).deletarUsuario(1);
    }

    @Test
    @SneakyThrows
    void deletarUsuario_deveRetornarNotFound_quandoNaoExistir() {
        doThrow(new NotFoundException("Usuário não encontrado."))
            .when(service).deletarUsuario(1);

        mockMvc.perform(delete(API_URL + "deletar/1"))
            .andExpect(status().isNotFound());

        verify(service).deletarUsuario(1);
    }

    @Test
    @SneakyThrows
    void deletarUsuario_deveRetornarValidationException_quandoUsuarioComEmprestimoAberto() {
        doThrow(new ValidacaoException("Não é possível excluir usuários com empréstimos em aberto."))
            .when(service).deletarUsuario(1);

        mockMvc.perform(delete(API_URL + "deletar/1"))
            .andExpect(status().isBadRequest());

        verify(service).deletarUsuario(1);
    }
}