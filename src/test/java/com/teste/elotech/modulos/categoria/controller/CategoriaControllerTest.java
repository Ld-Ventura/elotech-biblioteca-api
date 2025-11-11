package com.teste.elotech.modulos.categoria.controller;

import com.teste.elotech.modulos.categoria.service.CategoriaService;
import com.teste.elotech.modulos.comum.exceptions.NotFoundException;
import com.teste.elotech.modulos.comum.exceptions.ValidacaoException;
import lombok.SneakyThrows;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static com.teste.elotech.modulos.categoria.helper.CategoriaHelper.umaCategoriaRequest;
import static comum.TestsHelper.convertObjectToJsonBytes;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CategoriaController.class)
class CategoriaControllerTest {

    private static final String API_URL = "/api/categoria";

    @Autowired
    private MockMvc mockMvc;
    @MockitoBean
    private CategoriaService service;

    @Test
    @SneakyThrows
    void listarTodasCategorias_deveRetornarLista_quandoChamado() {
        mockMvc.perform(get(API_URL + "/listar-todas"))
            .andExpect(status().isOk());

        verify(service).listarTodasCategorias();
    }

    @Test
    @SneakyThrows
    void getCategoria_deveRetornarCategoria_quandoExistir() {
        mockMvc.perform(get(API_URL + "/buscar")
                .param("id", "1"))
            .andExpect(status().isOk());

        verify(service).getCategoria(1);
    }

    @Test
    @SneakyThrows
    void salvarCategoria_deveSavalrNovaCategoria_quandoChamado() {
        var request = umaCategoriaRequest();
        mockMvc.perform(post(API_URL + "/salvar")
                .contentType(MediaType.APPLICATION_JSON)
                .content(convertObjectToJsonBytes(umaCategoriaRequest())))
            .andExpect(status().isCreated());

        verify(service).salvarCategoria(request);
    }

    @Test
    @SneakyThrows
    void salvarCategoria_deveRetornarBadRequest_quandoCategoriaJaCadastrada() {
        var request = umaCategoriaRequest();
        when(service.salvarCategoria(request)).thenThrow(new ValidacaoException("Categoria já cadastrada."));

        mockMvc.perform(post(API_URL + "/salvar")
                .contentType(MediaType.APPLICATION_JSON)
                .content(convertObjectToJsonBytes(request)))
            .andExpect(status().isBadRequest());

        verify(service).salvarCategoria(request);
    }

    @Test
    @SneakyThrows
    void getCategoria_deveRetornarNotFound_quandoNaoExistir() {
        when(service.getCategoria(1)).thenThrow(new NotFoundException("Categoria não encontrada."));

        mockMvc.perform(get(API_URL + "/buscar")
                .param("id", "1"))
            .andExpect(status().isNotFound());

        verify(service).getCategoria(1);
    }

    @Test
    @SneakyThrows
    void atualizarCategoria_deveAtualizarCategoria_quandoExistir() {
        var request = umaCategoriaRequest();

        mockMvc.perform(post(API_URL + "/atualizar/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(convertObjectToJsonBytes(request)))
            .andExpect(status().isOk());

        verify(service).atualizar(1, request);
    }

    @Test
    @SneakyThrows
    void atualizarCategoria_deveRetornarNotFound_quandoNaoExistir() {
        var request = umaCategoriaRequest();
        when(service.atualizar(1, request)).thenThrow(new NotFoundException("Categoria não encontrada."));

        mockMvc.perform(post(API_URL + "/atualizar/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(convertObjectToJsonBytes(request)))
            .andExpect(status().isNotFound());

        verify(service).atualizar(1, request);
    }

    @Test
    @SneakyThrows
    void deletarCategoria_deveDeletarCategoria_quandoExistir() {
        mockMvc.perform(delete(API_URL + "/deletar/1"))
            .andExpect(status().isNoContent());

        verify(service).deletar(1);
    }

    @Test
    @SneakyThrows
    void deletarCategoria_deveRetornarNotFound_quandoNaoExistir() {
        doThrow(new NotFoundException("Categoria não encontrada."))
            .when(service).deletar(1);

        mockMvc.perform(delete(API_URL + "/deletar/1"))
            .andExpect(status().isNotFound());

        verify(service).deletar(1);
    }

    @Test
    @SneakyThrows
    void deletarCategoria_deveRetornarBadRequest_quandoPossuiLivrosEmEmprestimo() {
        doThrow(new ValidacaoException("Não é possivel excluir uma categoria que possua livros com empréstimos em aberto."))
            .when(service).deletar(1);

        mockMvc.perform(delete(API_URL + "/deletar/1"))
            .andExpect(status().isBadRequest());

        verify(service).deletar(1);
    }

    @Test
    @SneakyThrows
    void atualizarCategoria_deveRetornarBadRequest_quandoCategoriaJaExiste() {
        var request = umaCategoriaRequest();
        when(service.atualizar(1, request)).thenThrow(new ValidacaoException("Categoria já cadastrada."));

        mockMvc.perform(post(API_URL + "/atualizar/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(convertObjectToJsonBytes(request)))
            .andExpect(status().isBadRequest());

        verify(service).atualizar(1, request);
    }
}