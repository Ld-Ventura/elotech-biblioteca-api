package com.teste.elotech.modulos.usuario.dto;

import com.querydsl.core.BooleanBuilder;
import com.teste.elotech.modulos.comum.utils.DateUtils;
import com.teste.elotech.modulos.usuario.repository.UsuarioPredicate;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public record UsuarioFiltros(String nome,
                             String email,
                             @DateTimeFormat(pattern = "dd/MM/yyyy")
                             LocalDate dataInicial,
                             @DateTimeFormat(pattern = "dd/MM/yyyy")
                             LocalDate dataFinal,
                             boolean buscarRecomendacoes) {


    public BooleanBuilder toPredicate() {
        validarDataInicialPosteriorDataFinal();
        return new UsuarioPredicate()
            .comNome(nome != null ? nome.trim() : null)
            .comEmail(email != null ? email.trim() : null)
            .comDataCadastroEntre(dataInicial, dataFinal)
            .build();
    }

    private void validarDataInicialPosteriorDataFinal() {
        DateUtils.validarDataInicialPosteriorDataFinal(this.dataInicial, this.dataFinal);
    }
}
