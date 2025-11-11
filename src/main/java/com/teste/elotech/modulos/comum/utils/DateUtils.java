package com.teste.elotech.modulos.comum.utils;

import com.teste.elotech.modulos.comum.exceptions.ValidacaoException;

import java.time.LocalDate;

public class DateUtils {

    public static void validarDataInicialPosteriorDataFinal(LocalDate dataInicial, LocalDate dataFinal) {
        if (dataInicial != null && dataFinal != null && dataInicial.isAfter(dataFinal)) {
            throw new ValidacaoException("Data inicial não pode ser posterior a data final.");
        }
    }
}
