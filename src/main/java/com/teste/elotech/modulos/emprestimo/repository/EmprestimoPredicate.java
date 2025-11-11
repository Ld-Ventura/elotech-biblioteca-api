package com.teste.elotech.modulos.emprestimo.repository;

import com.teste.elotech.config.infra.PredicateBase;
import com.teste.elotech.modulos.comum.enums.EStatusEmprestimo;

import java.time.LocalDate;

import static com.teste.elotech.modulos.emprestimo.model.QEmprestimo.*;

public class EmprestimoPredicate extends PredicateBase {

    public EmprestimoPredicate comUsuario(Integer usuarioId) {
        if (usuarioId != null) {
            builder.and(emprestimo.usuario.id.eq(usuarioId));
        }
        return this;
    }

    public EmprestimoPredicate comLivro(Integer livroId) {
        if (livroId != null) {
            builder.and(emprestimo.livro.id.eq(livroId));
        }
        return this;
    }

    public EmprestimoPredicate comIsbn(String isbn) {
        if (isbn != null) {
            builder.and(emprestimo.livro.isbn.containsIgnoreCase(isbn));
        }
        return this;
    }

    public EmprestimoPredicate comDataEmprestimoEntre(LocalDate dataInicial, LocalDate dataFinal) {
        if (dataInicial != null && dataFinal != null) {
            builder.and(emprestimo.dataEmprestimo.between(dataInicial, dataFinal));
        }
        return this;
    }

    public EmprestimoPredicate comDataDevolucaoEntre(LocalDate dataInicial, LocalDate dataFinal) {
        if (dataInicial != null && dataFinal != null) {
            builder.and(emprestimo.dataDevolucao.between(dataInicial, dataFinal));
        }
        return this;
    }

    public EmprestimoPredicate comStatus(EStatusEmprestimo status) {
        if (status != null) {
            builder.and(emprestimo.status.eq(status));
        }
        return this;
    }
    
}
