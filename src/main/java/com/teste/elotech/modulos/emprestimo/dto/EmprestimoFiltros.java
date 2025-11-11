package com.teste.elotech.modulos.emprestimo.dto;

import com.querydsl.core.BooleanBuilder;
import com.teste.elotech.modulos.comum.enums.EStatusEmprestimo;
import com.teste.elotech.modulos.comum.enums.EStausLivro;
import com.teste.elotech.modulos.comum.utils.DateUtils;
import com.teste.elotech.modulos.emprestimo.repository.EmprestimoPredicate;
import com.teste.elotech.modulos.livro.repository.LivroPredicate;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public record EmprestimoFiltros(Integer usuarioId,
                                Integer livroId,
                                String isbn,
                                @DateTimeFormat(pattern = "dd/MM/yyyy")
                                LocalDate dataInicialEmprestimo,
                                @DateTimeFormat(pattern = "dd/MM/yyyy")
                                LocalDate dataFinalEmprestimo,
                                @DateTimeFormat(pattern = "dd/MM/yyyy")
                                LocalDate dataInicialDevolucao,
                                @DateTimeFormat(pattern = "dd/MM/yyyy")
                                LocalDate dataFinalDevolucao,
                                String status) {


    public BooleanBuilder toPredicate() {
        validarDataInicialPosteriorDataFinal();
        return new EmprestimoPredicate()
            .comUsuario(usuarioId)
            .comLivro(livroId)
            .comIsbn(isbn)
            .comDataEmprestimoEntre(dataInicialEmprestimo, dataFinalEmprestimo)
            .comDataDevolucaoEntre(dataInicialDevolucao, dataFinalDevolucao)
            .comStatus(status != null ? EStatusEmprestimo.valueOf(status) : null)
            .build();
    }

    public void validarDataInicialPosteriorDataFinal() {
        DateUtils.validarDataInicialPosteriorDataFinal(this.dataInicialEmprestimo, this.dataFinalEmprestimo);
        DateUtils.validarDataInicialPosteriorDataFinal(this.dataInicialDevolucao, this.dataFinalDevolucao);
        DateUtils.validarDataInicialPosteriorDataFinal(this.dataInicialEmprestimo, this.dataInicialDevolucao);
    }
}
