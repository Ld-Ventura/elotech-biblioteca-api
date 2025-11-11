package com.teste.elotech.modulos.googleBooks.controller;

import com.teste.elotech.modulos.googleBooks.service.GoogleBooksService;
import lombok.SneakyThrows;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static com.teste.elotech.modulos.livro.helper.LivroHelper.umLivroRequest;
import static comum.TestsHelper.convertObjectToJsonBytes;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(GoogleBooksController.class)
public class GoogleBooksControllerTest {


    private static final String API_URL = "/api/google-books";

    @Autowired
    private MockMvc mockMvc;
    @MockitoBean
    private GoogleBooksService service;

    @Test
    @SneakyThrows
    void buscarLivros_deveRetornarLista_quandoChamado() {
        mockMvc.perform(get(API_URL + "/buscar")
                .param("nomeLivro", "Teste"))
            .andExpect(status().isOk());

        verify(service).buscarLivros("Teste");
    }

    @Test
    @SneakyThrows
    void salvarLivro_deveSalvarNovoLivro_quandoChamado() {
        var request = umLivroRequest();
        mockMvc.perform(post(API_URL + "/salvar")
                .contentType(MediaType.APPLICATION_JSON)
                .content(convertObjectToJsonBytes(request)))
            .andExpect(status().isOk());

        verify(service).salvar(request);
    }
}
