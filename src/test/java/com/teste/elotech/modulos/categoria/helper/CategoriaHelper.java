package com.teste.elotech.modulos.categoria.helper;

import com.teste.elotech.modulos.categoria.dto.CategoriaRequest;
import com.teste.elotech.modulos.categoria.model.Categoria;

public class CategoriaHelper {

    public static Categoria umaCategoria() {
        return Categoria.builder()
            .id(1)
            .nome("Romance")
            .build();
    }

    public static Categoria outraCategoria() {
        return Categoria.builder()
            .id(2)
            .nome("Terror")
            .build();
    }

    public static CategoriaRequest umaCategoriaRequest() {
        return new CategoriaRequest("Romance");
    }

    public static CategoriaRequest outraCategoriaRequest() {
        return new CategoriaRequest("Terror");
    }
}
