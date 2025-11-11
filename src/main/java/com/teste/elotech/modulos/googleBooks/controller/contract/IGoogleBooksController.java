package com.teste.elotech.modulos.googleBooks.controller.contract;

import com.teste.elotech.modulos.livro.dto.LivroRequest;
import com.teste.elotech.modulos.livro.dto.LivroResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public interface IGoogleBooksController {

    @GetMapping("buscar")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Buscar livro por nome no GoogleBooks")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200"),
        @ApiResponse(responseCode = "400"),
        @ApiResponse(responseCode = "404", content = @Content)
    })
    List<LivroResponse> buscarLivros(@RequestParam String nomeLivro);

    @PostMapping("salvar")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Salvar livro do GoogleBooks")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200"),
        @ApiResponse(responseCode = "400"),
        @ApiResponse(responseCode = "404", content = @Content)
    })
    LivroResponse salvarLivro(@RequestBody LivroRequest livroRequest);
}
