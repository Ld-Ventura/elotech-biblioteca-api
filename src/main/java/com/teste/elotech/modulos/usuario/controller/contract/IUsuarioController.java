package com.teste.elotech.modulos.usuario.controller.contract;

import com.teste.elotech.config.dto.PageRequest;
import com.teste.elotech.modulos.usuario.dto.UsuarioFiltros;
import com.teste.elotech.modulos.usuario.dto.UsuarioRequest;
import com.teste.elotech.modulos.usuario.dto.UsuarioResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

public interface IUsuarioController {

    @GetMapping("listar-todos")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Listar todos usuários")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201"),
        @ApiResponse(responseCode = "400"),
        @ApiResponse(responseCode = "401"),
        @ApiResponse(responseCode = "403", content = @Content)
    })
    Page<UsuarioResponse> listarTodosUsuarios(PageRequest pageRequest, UsuarioFiltros filtros);

    @PostMapping("salvar-usuario")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Cadastrar novo usuário")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201"),
        @ApiResponse(responseCode = "400"),
        @ApiResponse(responseCode = "401"),
        @ApiResponse(responseCode = "403", content = @Content)
    })
    UsuarioResponse salvarUsuario(@RequestBody @Validated UsuarioRequest request);

    @GetMapping("buscar-usuario")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Buscar usuário por ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200"),
        @ApiResponse(responseCode = "400"),
        @ApiResponse(responseCode = "404", content = @Content)
    })
    UsuarioResponse getUsuario(@RequestParam Integer id);

    @PostMapping(path = "atualizar/{id}")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Atualizar Usuário")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200"),
        @ApiResponse(responseCode = "400"),
        @ApiResponse(responseCode = "401"),
        @ApiResponse(responseCode = "403"),
        @ApiResponse(responseCode = "404")
    })
    UsuarioResponse atualizarUsuario(@PathVariable Integer id,
                                     @RequestBody UsuarioRequest request);

    @DeleteMapping(path = "deletar/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Deletar Usuário")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200"),
        @ApiResponse(responseCode = "400"),
        @ApiResponse(responseCode = "401"),
        @ApiResponse(responseCode = "403"),
        @ApiResponse(responseCode = "404")
    })
    void deletarUsuario(@PathVariable Integer id);
}
