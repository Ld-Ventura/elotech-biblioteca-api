package com.teste.elotech.modulos.emprestimo.dto;

import org.junit.jupiter.api.Test;

import java.util.List;

import static com.teste.elotech.modulos.emprestimo.helper.EmprestimoHelper.outroEmprestimo;
import static com.teste.elotech.modulos.emprestimo.helper.EmprestimoHelper.umEmprestimo;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.tuple;

class EmprestimoResponseTest {

    @Test
    void of_deveRetornarEmprestimoResponse_quandoChamado() {
        assertThat(EmprestimoResponse.of(umEmprestimo()))
            .extracting(EmprestimoResponse::id, EmprestimoResponse::livroNome, EmprestimoResponse::usuarioNome,
                EmprestimoResponse::dataEmprestimo, EmprestimoResponse::dataDevolucao, EmprestimoResponse::status)
            .containsExactly(1, "Clean Code", "Usuario Um", "12/05/2024", "15/06/2024", "Entregue");

    }

    @Test
    void of_deveRetornarListaEmprestimoResponse_quandoChamado() {
        assertThat(EmprestimoResponse.of(List.of(umEmprestimo(), outroEmprestimo())))
            .extracting(EmprestimoResponse::id, EmprestimoResponse::livroNome, EmprestimoResponse::usuarioNome,
                EmprestimoResponse::dataEmprestimo, EmprestimoResponse::dataDevolucao, EmprestimoResponse::status)
            .containsExactly(tuple(1, "Clean Code", "Usuario Um", "12/05/2024", "15/06/2024", "Entregue"),
                tuple(2, "Design Patterns", "Usuario Dois", "22/06/2025", "---", "Atrasado"));

    }
}
