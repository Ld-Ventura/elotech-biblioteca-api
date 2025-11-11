package com.teste.elotech.modulos.livro.dto;

import com.querydsl.core.BooleanBuilder;
import com.teste.elotech.modulos.comum.enums.EStausLivro;
import com.teste.elotech.modulos.comum.utils.DateUtils;
import com.teste.elotech.modulos.livro.repository.LivroPredicate;
import com.teste.elotech.modulos.usuario.repository.UsuarioPredicate;
import org.springframework.format.annotation.DateTimeFormat;

import java.net.Inet4Address;
import java.time.LocalDate;

public record LivroFiltros(String titulo,
                           String autor,
                           String isbn,
                           @DateTimeFormat(pattern = "dd/MM/yyyy")
                             LocalDate dataInicial,
                           @DateTimeFormat(pattern = "dd/MM/yyyy")
                             LocalDate dataFinal,
                           String status,
                           Integer categoriaId)
{


    public BooleanBuilder toPredicate() {
        validarDataInicialPosteriorDataFinal();
        return new LivroPredicate()
            .comTitulo(titulo)
            .comAutor(autor)
            .comIsbn(isbn)
            .comDataPublicacaoEntre(dataInicial, dataFinal)
            .comStatus(status != null ? EStausLivro.valueOf(status) : null)
            .comCategoria(categoriaId)
            .build();
    }

    private void validarDataInicialPosteriorDataFinal() {
        DateUtils.validarDataInicialPosteriorDataFinal(this.dataInicial, this.dataFinal);
    }
}
