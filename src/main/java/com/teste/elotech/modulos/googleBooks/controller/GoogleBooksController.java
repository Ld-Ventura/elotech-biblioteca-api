package com.teste.elotech.modulos.googleBooks.controller;

import com.teste.elotech.modulos.googleBooks.controller.contract.IGoogleBooksController;
import com.teste.elotech.modulos.googleBooks.service.GoogleBooksService;
import com.teste.elotech.modulos.livro.dto.LivroRequest;
import com.teste.elotech.modulos.livro.dto.LivroResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/google-books" )
public class GoogleBooksController implements IGoogleBooksController {

    private final GoogleBooksService googleBooksService;

    public List<LivroResponse> buscarLivros(@RequestParam String nomeLivro) {
        return googleBooksService.buscarLivros(nomeLivro);
    }

    @Override
    public LivroResponse salvarLivro(@RequestBody LivroRequest livroRequest) {
        return googleBooksService.salvar(livroRequest);
    }
}