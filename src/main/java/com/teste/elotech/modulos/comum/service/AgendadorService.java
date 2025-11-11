package com.teste.elotech.modulos.comum.service;

import com.teste.elotech.modulos.emprestimo.service.EmprestimoService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

@EnableScheduling
@RequiredArgsConstructor
public class AgendadorService {
    
    private final EmprestimoService emprestimoService;

    @Scheduled(cron = "0 0 0 * * *")
    public void verificarEmprestimosEmAtraso() {
        emprestimoService.verificarEmprestimosEmAtraso();
    }
}
