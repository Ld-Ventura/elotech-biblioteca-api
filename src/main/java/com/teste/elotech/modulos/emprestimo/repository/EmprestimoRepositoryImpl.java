package com.teste.elotech.modulos.emprestimo.repository;

import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.Tuple;
import com.querydsl.jpa.impl.JPAQueryFactory;
import com.teste.elotech.config.dto.PageRequest;
import com.teste.elotech.modulos.emprestimo.dto.EmprestimoResponse;
import com.teste.elotech.modulos.emprestimo.model.Emprestimo;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

import java.time.LocalDate;
import java.util.List;

import static com.teste.elotech.modulos.categoria.model.QCategoria.categoria;
import static com.teste.elotech.modulos.comum.enums.EStatusEmprestimo.ABERTO;
import static com.teste.elotech.modulos.emprestimo.model.QEmprestimo.emprestimo;
import static com.teste.elotech.modulos.livro.model.QLivro.livro;

@RequiredArgsConstructor
public class EmprestimoRepositoryImpl implements EmprestimoRepositoryCustom {

    private final EntityManager entityManager;

    @Override
    public Page<EmprestimoResponse> findEmprestimosPage(PageRequest pageRequest, BooleanBuilder predicate) {
        var emprestimos = new JPAQueryFactory(entityManager)
            .selectFrom(emprestimo)
            .where(predicate)
            .offset(pageRequest.getOffset())
            .limit(pageRequest.getPageSize())
            .orderBy(emprestimo.dataDevolucao.desc())
            .fetch();
        var response = EmprestimoResponse.of(emprestimos);
        return new PageImpl<>(response, pageRequest, response.size());
    }

    @Override
    public List<Tuple> findRecomendacoesByUserIds(List<Integer> userIds) {
        return new JPAQueryFactory(entityManager)
            .select(emprestimo.usuario.id, categoria.id, emprestimo.count())
            .from(emprestimo)
            .join(emprestimo.livro, livro)
            .join(livro.categoria, categoria)
            .where(emprestimo.usuario.id.in(userIds))
            .groupBy(emprestimo.usuario.id, categoria.id)
            .orderBy(emprestimo.count().desc())
            .fetch();
    }

    @Override
    public List<Emprestimo> findAllEmprestimosAtrasandoHoje() {
        return new JPAQueryFactory(entityManager)
            .selectFrom(emprestimo)
            .where(emprestimo.dataDevolucao.before(LocalDate.now())
                .and(emprestimo.status.eq(ABERTO)))
            .fetch();
    }
}
