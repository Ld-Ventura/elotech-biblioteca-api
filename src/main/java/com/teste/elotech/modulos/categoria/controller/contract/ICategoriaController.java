package com.teste.elotech.modulos.categoria.controller.contract;

import com.teste.elotech.modulos.categoria.dto.CategoriaRequest;
import com.teste.elotech.modulos.categoria.dto.CategoriaResponse;
import com.teste.elotech.modulos.livro.dto.LivroRequest;
import com.teste.elotech.modulos.livro.dto.LivroResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public interface ICategoriaController {

    @GetMapping("listar-todas")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Listar todas as Categorias")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201"),
        @ApiResponse(responseCode = "400"),
        @ApiResponse(responseCode = "401"),
        @ApiResponse(responseCode = "403", content = @Content)
    })
    List<CategoriaResponse> listarTodasCategorias();

    @PostMapping("salvar")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Cadastrar nova categoria")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201"),
        @ApiResponse(responseCode = "400"),
        @ApiResponse(responseCode = "401"),
        @ApiResponse(responseCode = "403", content = @Content)
    })
    CategoriaResponse salvarCategoria(@RequestBody @Validated CategoriaRequest request);

    @GetMapping("buscar")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Buscar categoria por ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200"),
        @ApiResponse(responseCode = "400"),
        @ApiResponse(responseCode = "404", content = @Content)
    })
    CategoriaResponse getCategoria(@RequestParam Integer id);

    @PostMapping(path = "atualizar/{id}")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Atualizar categoria")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200"),
        @ApiResponse(responseCode = "400"),
        @ApiResponse(responseCode = "401"),
        @ApiResponse(responseCode = "403"),
        @ApiResponse(responseCode = "404")
    })
    CategoriaResponse atualizarCategoria(@PathVariable Integer id,
                                 @RequestBody CategoriaRequest request);

    @DeleteMapping(path = "deletar/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Deletar categoria")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200"),
        @ApiResponse(responseCode = "400"),
        @ApiResponse(responseCode = "401"),
        @ApiResponse(responseCode = "403"),
        @ApiResponse(responseCode = "404")
    })
    void deletarCategoria(@PathVariable Integer id);
}
