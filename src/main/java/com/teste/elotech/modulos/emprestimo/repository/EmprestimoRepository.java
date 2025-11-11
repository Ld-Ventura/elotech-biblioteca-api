package com.teste.elotech.modulos.emprestimo.repository;

import com.teste.elotech.modulos.comum.enums.EStatusEmprestimo;
import com.teste.elotech.modulos.comum.enums.EStausLivro;
import com.teste.elotech.modulos.emprestimo.model.Emprestimo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, Integer>, EmprestimoRepositoryCustom {

    boolean existsByUsuarioIdAndStatusNot(Integer idUsuario, EStatusEmprestimo status);

    boolean existsByUsuarioIdAndStatus(Integer idUsuario, EStatusEmprestimo status);

}
