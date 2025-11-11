package com.teste.elotech.modulos.emprestimo.controller;

import com.teste.elotech.config.dto.PageRequest;
import com.teste.elotech.modulos.emprestimo.controller.contract.IEmprestimoController;
import com.teste.elotech.modulos.emprestimo.dto.EmprestimoFiltros;
import com.teste.elotech.modulos.emprestimo.dto.EmprestimoRequest;
import com.teste.elotech.modulos.emprestimo.dto.EmprestimoResponse;
import com.teste.elotech.modulos.emprestimo.service.EmprestimoService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/emprestimo")
public class EmprestimoController implements IEmprestimoController {

    private final EmprestimoService service;

    @Override
    public Page<EmprestimoResponse> listarTodosEmprestimos(PageRequest pageRequest, EmprestimoFiltros filtros) {
        return service.listarTodos(pageRequest, filtros);
    }

    @Override
    public EmprestimoResponse savarEmprestimo(@RequestBody @Validated EmprestimoRequest request) {
        return service.salvarEmprestimo(request);
    }

    @Override
    public void atualizarEmprestimo(@PathVariable Integer id) {
        service.atualizarEmprestimo(id);
    }
}
