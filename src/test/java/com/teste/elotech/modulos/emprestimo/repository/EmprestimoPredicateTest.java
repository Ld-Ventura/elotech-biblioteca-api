package com.teste.elotech.modulos.emprestimo.repository;

import com.teste.elotech.modulos.comum.enums.EStatusEmprestimo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

class EmprestimoPredicateTest {

    private EmprestimoPredicate predicate;

    @BeforeEach
    public void setup() {
        predicate = new EmprestimoPredicate();
    }

    @Test
    void comUsuario() {
        assertThat(predicate.comUsuario(1).build().toString())
            .isEqualTo("emprestimo.usuario.id = 1");

    }

    @Test
    public void comLivro() {
        assertThat(predicate.comLivro(1).build().toString())
            .isEqualTo("emprestimo.livro.id = 1");
    }

    @Test
    public void comIsbn() {
        assertThat(predicate.comIsbn("800n0n1").build().toString())
            .isEqualTo("containsIc(emprestimo.livro.isbn,800n0n1)");
    }

    @Test
    public void comDataEmprestimoEntre() {
        assertThat(predicate.comDataEmprestimoEntre(LocalDate.of(2025, 04, 23),
                LocalDate.of(2025, 05, 23))
            .build().toString())
            .isEqualTo("emprestimo.dataEmprestimo between 2025-04-23 and 2025-05-23");
    }

    @Test
    public void comDataDevolucaoEntre() {
        assertThat(predicate.comDataDevolucaoEntre(LocalDate.of(2025, 04, 23),
                LocalDate.of(2025, 05, 23))
            .build().toString())
            .isEqualTo("emprestimo.dataDevolucao between 2025-04-23 and 2025-05-23");
    }

    @Test
    public void comStatus() {
        assertThat(predicate.comStatus(EStatusEmprestimo.ATRASADO).build().toString())
            .isEqualTo("emprestimo.status = ATRASADO");
    }
}
