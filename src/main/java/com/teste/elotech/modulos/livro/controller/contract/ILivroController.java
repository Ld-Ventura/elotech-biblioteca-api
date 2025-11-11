package com.teste.elotech.modulos.livro.controller.contract;

import com.teste.elotech.config.dto.PageRequest;
import com.teste.elotech.modulos.livro.dto.LivroFiltros;
import com.teste.elotech.modulos.livro.dto.LivroRequest;
import com.teste.elotech.modulos.livro.dto.LivroResponse;
import com.teste.elotech.modulos.usuario.dto.UsuarioFiltros;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

public interface ILivroController {

    @GetMapping("listar-todos")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Listar todos os Livros")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201"),
        @ApiResponse(responseCode = "400"),
        @ApiResponse(responseCode = "401"),
        @ApiResponse(responseCode = "403", content = @Content)
    })
    Page<LivroResponse> listarTodosLivros(PageRequest pageRequest, LivroFiltros filtros);

    @PostMapping("salvar")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Cadastrar novo livro")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201"),
        @ApiResponse(responseCode = "400"),
        @ApiResponse(responseCode = "401"),
        @ApiResponse(responseCode = "403", content = @Content)
    })
    LivroResponse salvarLivro(@RequestBody @Validated LivroRequest request);

    @GetMapping("buscar")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Buscar livro por ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200"),
        @ApiResponse(responseCode = "400"),
        @ApiResponse(responseCode = "404", content = @Content)
    })
    LivroResponse getLivro(@RequestParam Integer id);

    @PostMapping(path = "atualizar/{id}")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Atualizar Livro")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200"),
        @ApiResponse(responseCode = "400"),
        @ApiResponse(responseCode = "401"),
        @ApiResponse(responseCode = "403"),
        @ApiResponse(responseCode = "404")
    })
    LivroResponse atualizarLivro(@PathVariable Integer id,
                                 @RequestBody LivroRequest request);

    @DeleteMapping(path = "deletar/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Deletar Livro")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200"),
        @ApiResponse(responseCode = "400"),
        @ApiResponse(responseCode = "401"),
        @ApiResponse(responseCode = "403"),
        @ApiResponse(responseCode = "404")
    })
    void deletarLivro(@PathVariable Integer id);
}
