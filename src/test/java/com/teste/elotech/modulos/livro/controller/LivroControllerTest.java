package com.teste.elotech.modulos.livro.controller;


import com.teste.elotech.config.dto.PageRequest;
import com.teste.elotech.modulos.comum.exceptions.NotFoundException;
import com.teste.elotech.modulos.comum.exceptions.ValidacaoException;
import com.teste.elotech.modulos.livro.service.LivroService;
import lombok.SneakyThrows;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static com.teste.elotech.modulos.livro.helper.LivroHelper.umLivroFiltro;
import static com.teste.elotech.modulos.livro.helper.LivroHelper.umLivroRequest;
import static comum.TestsHelper.convertObjectToJsonBytes;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(LivroController.class)
class LivroControllerTest {

    private static final String API_URL = "/api/livro";

    @Autowired
    private MockMvc mockMvc;
    @MockitoBean
    private LivroService service;

    @Test
    @SneakyThrows
    void listarTodosLivros_deveRetornarLista_quandoChamado() {
        var filtros = umLivroFiltro();

        mockMvc.perform(get(API_URL + "/listar-todos")
                .param("page", "0")
                .param("size", "10"))
            .andExpect(status().isOk());

        verify(service).listarTodosLivros(any(PageRequest.class), any(filtros.getClass()));
    }

    @Test
    @SneakyThrows
    void salvarLivro_deveSalvarNovoLivro_quandoChamado() {
        var request = umLivroRequest();
        mockMvc.perform(post(API_URL + "/salvar")
                .contentType(MediaType.APPLICATION_JSON)
                .content(convertObjectToJsonBytes(request)))
            .andExpect(status().isCreated());

        verify(service).salvarLivro(request);
    }

    @Test
    @SneakyThrows
    void getLivro_deveRetornarLivro_quandoExistir() {
        mockMvc.perform(get(API_URL + "/buscar")
                .param("id", "1"))
            .andExpect(status().isOk());

        verify(service).getLivro(1);
    }

    @Test
    @SneakyThrows
    void getLivro_deveRetorarNotFound_quandoNaoExistir() {
        when(service.getLivro(1)).thenThrow(new NotFoundException("Livro não encontrado."));

        mockMvc.perform(get(API_URL + "/buscar")
                .param("id", "1"))
            .andExpect(status().isNotFound());

        verify(service).getLivro(1);
    }

    @Test
    @SneakyThrows
    void atualizarLivro_deveAtualizarLivro_quandoExistir() {
        var request = umLivroRequest();

        mockMvc.perform(post(API_URL + "/atualizar/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(convertObjectToJsonBytes(request)))
            .andExpect(status().isOk());

        verify(service).atualizar(1, request);
    }

    @Test
    @SneakyThrows
    void atualizarLivro_deveRetornarNotFound_quandoNaoExistir() {
        var request = umLivroRequest();
        when(service.atualizar(1, request)).thenThrow(new NotFoundException("Livro não encontrado."));

        mockMvc.perform(post(API_URL + "/atualizar/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(convertObjectToJsonBytes(request)))
            .andExpect(status().isNotFound());

        verify(service).atualizar(1, request);
    }

    @Test
    @SneakyThrows
    void deletarLivro_deveDeletarLivro_quandoExistir() {
        mockMvc.perform(delete(API_URL + "/deletar/1"))
            .andExpect(status().isNoContent());

        verify(service).deletar(1);
    }

    @Test
    @SneakyThrows
    void deletarLivro_deveRetornarNotFound_quandoNaoExistir() {
        doThrow(new NotFoundException("Livro não encontrado."))
            .when(service).deletar(1);

        mockMvc.perform(delete(API_URL + "/deletar/1"))
            .andExpect(status().isNotFound());

        verify(service).deletar(1);
    }

    @Test
    @SneakyThrows
    void deletarLivro_deveRetornarValidationException_quandoNaoPuderSerExcluido() {
        doThrow(new ValidacaoException("Não é possível excluír ou emprestar livros com empréstimos em aberto."))
            .when(service).deletar(1);

        mockMvc.perform(delete(API_URL + "/deletar/1"))
            .andExpect(status().isBadRequest());

        verify(service).deletar(1);
    }
}