package com.teste.elotech.modulos.emprestimo.model;

import com.teste.elotech.modulos.comum.enums.EStatusEmprestimo;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static com.teste.elotech.modulos.emprestimo.helper.EmprestimoHelper.outroEmprestimo;
import static com.teste.elotech.modulos.livro.helper.LivroHelper.umLivro;
import static com.teste.elotech.modulos.usuario.helper.UsuairioHelper.umUsuario;
import static org.assertj.core.api.Assertions.assertThat;

class EmprestimoTest {

    @Test
    void of_deveCriarEmprestimo_quandoChamadoComDadosValidos() {
        var usuario = umUsuario();
        var livro = umLivro();
        assertThat(Emprestimo.of(usuario, livro))
            .extracting(Emprestimo::getStatus, Emprestimo::getDataEmprestimo, Emprestimo::getDataDevolucao,
                Emprestimo::getUsuario, Emprestimo::getLivro)
            .containsExactly(EStatusEmprestimo.ABERTO, LocalDate.now(), LocalDate.now().plusDays(30),
                usuario, livro);
    }

    @Test
    void atualizar_deveAtualizarEmprestimo_quandoChamarMetodoAtualizar() {
        var atrasado = outroEmprestimo();
        var dataEmprestimo = LocalDate.of(2025, 6, 22);
        assertThat(atrasado)
            .extracting(Emprestimo::getStatus, Emprestimo::getDataEmprestimo, Emprestimo::getDataDevolucao)
            .containsExactly(EStatusEmprestimo.ATRASADO, dataEmprestimo, null);

        atrasado.atualizarParaConcuido();

        assertThat(atrasado)
            .extracting(Emprestimo::getStatus, Emprestimo::getDataEmprestimo, Emprestimo::getDataDevolucao)
            .containsExactly(EStatusEmprestimo.ENTREGUE, dataEmprestimo, LocalDate.now());
    }
}