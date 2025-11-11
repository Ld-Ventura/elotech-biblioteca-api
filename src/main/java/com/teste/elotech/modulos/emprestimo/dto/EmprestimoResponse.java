package com.teste.elotech.modulos.emprestimo.dto;

import com.teste.elotech.modulos.emprestimo.model.Emprestimo;

import java.util.List;

import static com.teste.elotech.modulos.comum.utils.StringUtils.localDateToString;

public record EmprestimoResponse(
    Integer id,
    String usuarioNome,
    String livroNome,
    String dataEmprestimo,
    String dataDevolucao,
    String status
) {

    public static List<EmprestimoResponse> of(List<Emprestimo> emprestimos) {
        return emprestimos
            .stream()
            .map(EmprestimoResponse::of)
            .toList();
    }

    public static EmprestimoResponse of(Emprestimo emprestimo) {
        return new EmprestimoResponse(
            emprestimo.getId(),
            emprestimo.getUsuario().getNome(),
            emprestimo.getLivro().getTitulo(),
            localDateToString(emprestimo.getDataEmprestimo()),
            localDateToString(emprestimo.getDataDevolucao()),
            emprestimo.getStatus().getDescricao()
        );
    }
}