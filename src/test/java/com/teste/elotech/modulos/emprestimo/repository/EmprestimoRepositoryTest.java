package com.teste.elotech.modulos.emprestimo.repository;

import com.teste.elotech.config.dto.PageRequest;
import com.teste.elotech.modulos.emprestimo.dto.EmprestimoResponse;
import com.teste.elotech.modulos.emprestimo.model.Emprestimo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;

import static com.teste.elotech.modulos.comum.enums.EStatusEmprestimo.*;
import static org.assertj.core.api.AssertionsForClassTypes.tuple;
import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

@Sql(scripts = {
    "classpath:/scripts/initialData.sql"})
@DataJpaTest
@ActiveProfiles("test")
class EmprestimoRepositoryTest {

    @Autowired
    private EmprestimoRepository repository;

    @Test
    void existsByUsuarioIdAndStatusNot_deveRetonarTrue_quandoExistir() {
        assertThat(repository.existsByUsuarioIdAndStatusNot(1, ABERTO))
            .isTrue();
    }

    @Test
    void existsByUsuarioIdAndStatusNot_deveRetonarFalse_quandoNaoExistir() {
        assertThat(repository.existsByUsuarioIdAndStatusNot(1, ENTREGUE))
            .isFalse();
    }

    @Test
    void existsByUsuarioIdAndStatus_deveRetonarTrue_quandoExistir() {
        assertThat(repository.existsByUsuarioIdAndStatus(1, ENTREGUE))
            .isTrue();
    }

    @Test
    void existsByUsuarioIdAndStatus_deveRetonarFalse_quandoNaoExistir() {
        assertThat(repository.existsByUsuarioIdAndStatus(999, ABERTO))
            .isFalse();
    }

    @Test
    void findEmprestimosPage_deveRetornarPagenaDeEmprestimos_quandoChamadoComFiltroLimpo() {
        var pageRequest = new PageRequest();
        var predicate = new EmprestimoPredicate();
        assertThat(repository.findEmprestimosPage(pageRequest, predicate.build()).getContent())
            .hasSize(3)
            .extracting(EmprestimoResponse::id)
            .containsExactly(3, 2, 1);
    }

    @Test
    void findRecomendacoesByUserIds_deveRetornarTupla_quandoChamado() {
        assertThat(repository.findRecomendacoesByUserIds(List.of(1, 2)))
            .hasSize(2);
    }

    @Test
    void findAllEmprestimosAtrasandoHoje_deveRetornarEmprestimosEmAtraso() {
        assertThat(repository.findAllEmprestimosAtrasandoHoje())
            .hasSize(1)
            .extracting(Emprestimo::getId, Emprestimo::getStatus)
            .containsExactly(tuple(3, ABERTO));
    }
}
