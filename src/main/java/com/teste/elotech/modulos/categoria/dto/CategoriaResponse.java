package com.teste.elotech.modulos.categoria.dto;

import com.teste.elotech.modulos.categoria.model.Categoria;

public record CategoriaResponse(
    Integer id,
    String nome
) {
    public static CategoriaResponse of(Categoria categoria) {
        return new CategoriaResponse(
            categoria.getId(),
            categoria.getNome()
        );
    }
}
