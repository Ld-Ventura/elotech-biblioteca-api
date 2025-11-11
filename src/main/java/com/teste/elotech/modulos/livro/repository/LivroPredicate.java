package com.teste.elotech.modulos.livro.repository;

import com.teste.elotech.config.infra.PredicateBase;
import com.teste.elotech.modulos.comum.enums.EStausLivro;
import com.teste.elotech.modulos.livro.model.QLivro;

import java.time.LocalDate;

public class LivroPredicate extends PredicateBase {

    public LivroPredicate comTitulo(String titulo) {
        if (titulo != null) {
            builder.and(QLivro.livro.titulo.containsIgnoreCase(titulo));
        }
        return this;
    }

    public LivroPredicate comAutor(String autor) {
        if (autor != null) {
            builder.and(QLivro.livro.autor.containsIgnoreCase(autor));
        }
        return this;
    }

    public LivroPredicate comIsbn(String isbn) {
        if (isbn != null) {
            builder.and(QLivro.livro.isbn.containsIgnoreCase(isbn));
        }
        return this;
    }

    public LivroPredicate comDataPublicacaoEntre(LocalDate dataInicio, LocalDate dataFim) {
        if (dataInicio != null && dataFim != null) {
            builder.and(QLivro.livro.dataPublicacao.between(dataFim, dataInicio)
            );
        }
        return this;
    }

    public LivroPredicate comStatus(EStausLivro stausLivro) {
        if (stausLivro != null) {
            builder.and(QLivro.livro.status.eq(stausLivro));
        }
        return this;
    }

    public LivroPredicate comCategoria(Integer categoriaId) {
        if (categoriaId != null) {
            builder.and(QLivro.livro.categoria.id.eq(categoriaId));
        }
        return this;
    }
}
