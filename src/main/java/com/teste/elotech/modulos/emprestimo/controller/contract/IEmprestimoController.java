package com.teste.elotech.modulos.emprestimo.controller.contract;

import com.teste.elotech.config.dto.PageRequest;
import com.teste.elotech.modulos.emprestimo.dto.EmprestimoFiltros;
import com.teste.elotech.modulos.emprestimo.dto.EmprestimoRequest;
import com.teste.elotech.modulos.emprestimo.dto.EmprestimoResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

public interface IEmprestimoController {

    @GetMapping("listar-todos")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Listar todos os Empréstimos")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201"),
        @ApiResponse(responseCode = "400"),
        @ApiResponse(responseCode = "401"),
        @ApiResponse(responseCode = "403", content = @Content)
    })
    Page<EmprestimoResponse> listarTodosEmprestimos(PageRequest pageRequest, EmprestimoFiltros filtros);

    @PostMapping("salvar-emprestimo")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Cadastrar novo empréstimo")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201"),
        @ApiResponse(responseCode = "400"),
        @ApiResponse(responseCode = "401"),
        @ApiResponse(responseCode = "403", content = @Content)
    })
    EmprestimoResponse savarEmprestimo(@RequestBody @Validated EmprestimoRequest request);

    @PatchMapping(path = "atualizar/{id}")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Atualizar Empréstimo")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200"),
        @ApiResponse(responseCode = "400"),
        @ApiResponse(responseCode = "401"),
        @ApiResponse(responseCode = "403"),
        @ApiResponse(responseCode = "404")
    })
    void atualizarEmprestimo(@PathVariable Integer id);
}
