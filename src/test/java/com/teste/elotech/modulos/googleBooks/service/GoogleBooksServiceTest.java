package com.teste.elotech.modulos.googleBooks.service;

import com.teste.elotech.modulos.googleBooks.dto.GoogleBooksResponse;
import com.teste.elotech.modulos.livro.dto.LivroResponse;
import com.teste.elotech.modulos.livro.service.LivroService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.RestTemplate;

import static com.teste.elotech.modulos.livro.helper.LivroHelper.umGoogleBooksResponse;
import static com.teste.elotech.modulos.livro.helper.LivroHelper.umLivroRequest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GoogleBooksServiceTest {

    @InjectMocks
    private GoogleBooksService service;
    @Mock
    private LivroService livroService;
    @Mock
    private RestTemplate restTemplate;

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(service, "apiUrl", "http://localhost:8080/teste/googlebooks");
        ReflectionTestUtils.setField(service, "apiKey", "teste-key");
    }

    @Test
    void buscarLivros_deveRetornarLivros_quandoChamado() {
        var url = "http://localhost:8080/teste/googlebooks?q=intitle:Teste&maxResults=5&key=teste-key";

        when(restTemplate.getForObject(url, GoogleBooksResponse.class))
            .thenReturn(umGoogleBooksResponse());
        assertThat(service.buscarLivros("Teste"))
            .hasSize(1)
            .extracting(LivroResponse::id, LivroResponse::titulo, LivroResponse::isbn)
            .containsExactly(tuple(null, "Clean Code", "9780132350884"));

        verify(restTemplate).getForObject(url, GoogleBooksResponse.class);
    }

    @Test
    void salvar_deveSalvarLivro_quandoChamado() {
        var request = umLivroRequest();
        service.salvar(request);
        verify(livroService).salvarLivro(request);
    }
}