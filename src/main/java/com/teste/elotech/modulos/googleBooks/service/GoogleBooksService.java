package com.teste.elotech.modulos.googleBooks.service;

import com.teste.elotech.modulos.comum.exceptions.NotFoundException;
import com.teste.elotech.modulos.googleBooks.dto.GoogleBooksResponse;
import com.teste.elotech.modulos.livro.dto.LivroRequest;
import com.teste.elotech.modulos.livro.dto.LivroResponse;
import com.teste.elotech.modulos.livro.service.LivroService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GoogleBooksService {

    private final LivroService livroService;
    private final RestTemplate restTemplate;
    @Value("${google.books.api.url}")
    private String apiUrl;
    @Value("${google.books.api.key:}")
    private String apiKey;

    public List<LivroResponse> buscarLivros(String nomeLivro) {
        var queryComPrefixo = "intitle:" + nomeLivro;

        var builder = UriComponentsBuilder.fromHttpUrl(apiUrl)
            .queryParam("q", queryComPrefixo)
            .queryParam("maxResults", 5);
        builder.queryParam("key", apiKey);

        var livrosGoogle = getGoogleBooksResponse(builder);
        return LivroResponse.of(livrosGoogle);
    }

    private GoogleBooksResponse getGoogleBooksResponse(UriComponentsBuilder builder) {
        var livrosGoogle = restTemplate.getForObject(builder.toUriString(), GoogleBooksResponse.class);
        if (livrosGoogle == null || livrosGoogle.getItems() == null) {
            throw new NotFoundException("Livro não encontrado. Verifique se o livro existe no Google Books e tente novamente.");
        }
        return livrosGoogle;
    }

    public LivroResponse salvar(LivroRequest livroRequest) {
        return livroService.salvarLivro(livroRequest);
    }
}