package com.teste.elotech.modulos.emprestimo.controller;

import com.teste.elotech.config.dto.PageRequest;
import com.teste.elotech.modulos.comum.exceptions.NotFoundException;
import com.teste.elotech.modulos.comum.exceptions.ValidacaoException;
import com.teste.elotech.modulos.emprestimo.service.EmprestimoService;
import lombok.SneakyThrows;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static com.teste.elotech.modulos.emprestimo.helper.EmprestimoHelper.umEmprestimoFiltro;
import static com.teste.elotech.modulos.emprestimo.helper.EmprestimoHelper.umEmprestimoRequest;
import static comum.TestsHelper.convertObjectToJsonBytes;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(EmprestimoController.class)
class EmprestimoControllerTest {

    private static final String API_URL = "/api/emprestimo";

    @Autowired
    private MockMvc mockMvc;
    @MockitoBean
    private EmprestimoService service;

    @Test
    @SneakyThrows
    void listarTodosLivros_deveRetornarLista_quandoChamado() {
        var filtros = umEmprestimoFiltro();

        mockMvc.perform(get(API_URL + "/listar-todos")
                .param("page", "0")
                .param("size", "10"))
            .andExpect(status().isOk());

        verify(service).listarTodos(any(PageRequest.class), any(filtros.getClass()));
    }

    @Test
    @SneakyThrows
    void salvarEmprestimo_deveSalvar_quandoChamado() {
        var request = umEmprestimoRequest();
        mockMvc.perform(post(API_URL + "/salvar-emprestimo")
                .contentType(MediaType.APPLICATION_JSON)
                .content(convertObjectToJsonBytes(request)))
            .andExpect(status().isCreated());

        verify(service).salvarEmprestimo(request);
    }

    @Test
    @SneakyThrows
    void atualizarEmprestimo_deveAtualizar_quandoExistir() {
        mockMvc.perform(patch(API_URL + "/atualizar/1"))
            .andExpect(status().isOk());

        verify(service).atualizarEmprestimo(1);
    }

    @Test
    @SneakyThrows
    void atualizar_deveRetornarNotFound_quandoNaoExistir() {
        doThrow(new NotFoundException("Empréstimo não encontrado."))
            .when(service).atualizarEmprestimo(1);

        mockMvc.perform(patch(API_URL + "/atualizar/1"))
            .andExpect(status().isNotFound());

        verify(service).atualizarEmprestimo(1);
    }

    @Test
    @SneakyThrows
    void atualizar_deveValidationException_quandoJaEntregue() {
        doThrow(new ValidacaoException("Esse empréstimo ja foi concluído anteriormente."))
            .when(service).atualizarEmprestimo(1);

        mockMvc.perform(patch(API_URL + "/atualizar/1"))
            .andExpect(status().isBadRequest());

        verify(service).atualizarEmprestimo(1);
    }
}