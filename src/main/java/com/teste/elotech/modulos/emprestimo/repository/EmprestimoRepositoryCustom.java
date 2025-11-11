package com.teste.elotech.modulos.emprestimo.repository;

import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.Tuple;
import com.teste.elotech.config.dto.PageRequest;
import com.teste.elotech.modulos.emprestimo.dto.EmprestimoResponse;
import com.teste.elotech.modulos.emprestimo.model.Emprestimo;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Map;

public interface EmprestimoRepositoryCustom {

    Page<EmprestimoResponse> findEmprestimosPage(PageRequest pageRequest, BooleanBuilder predicate);

    List<Tuple> findRecomendacoesByUserIds(List<Integer> userIds);

    List<Emprestimo> findAllEmprestimosAtrasandoHoje();
}
