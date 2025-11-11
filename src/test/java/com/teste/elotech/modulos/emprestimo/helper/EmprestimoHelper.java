package com.teste.elotech.modulos.emprestimo.helper;

import com.teste.elotech.modulos.comum.enums.EStatusEmprestimo;
import com.teste.elotech.modulos.emprestimo.dto.EmprestimoFiltros;
import com.teste.elotech.modulos.emprestimo.dto.EmprestimoRequest;
import com.teste.elotech.modulos.emprestimo.model.Emprestimo;

import java.time.LocalDate;

import static com.teste.elotech.modulos.livro.helper.LivroHelper.outroLivro;
import static com.teste.elotech.modulos.livro.helper.LivroHelper.umLivro;
import static com.teste.elotech.modulos.usuario.helper.UsuairioHelper.outroUsuario;
import static com.teste.elotech.modulos.usuario.helper.UsuairioHelper.umUsuario;

public class EmprestimoHelper {

    public static EmprestimoFiltros umEmprestimoFiltro() {
        return new EmprestimoFiltros(
            1,
            1,
            "83h3kd8265js6j",
            LocalDate.of(2025, 4, 23),
            LocalDate.of(2025, 5, 23),
            LocalDate.of(2026, 3, 12),
            LocalDate.of(2026, 4, 15),
            EStatusEmprestimo.ABERTO.name());
    }

    public static EmprestimoRequest umEmprestimoRequest() {
        return new EmprestimoRequest(1, 1);
    }

    public static Emprestimo umEmprestimo() {
        return Emprestimo.builder()
            .id(1)
            .usuario(umUsuario())
            .livro(umLivro())
            .dataEmprestimo(LocalDate.of(2024, 5, 12))
            .dataDevolucao(LocalDate.of(2024, 6, 15))
            .status(EStatusEmprestimo.ENTREGUE)
            .build();
    }

    public static Emprestimo outroEmprestimo() {
        return Emprestimo.builder()
            .id(2)
            .usuario(outroUsuario())
            .livro(outroLivro())
            .dataEmprestimo(LocalDate.of(2025, 6, 22))
            .status(EStatusEmprestimo.ATRASADO)
            .build();
    }

    public static Emprestimo outroEmprestimoAberto() {
        return Emprestimo.builder()
            .id(2)
            .usuario(outroUsuario())
            .livro(outroLivro())
            .dataEmprestimo(LocalDate.of(2025, 6, 22))
            .status(EStatusEmprestimo.ABERTO)
            .build();
    }
}
