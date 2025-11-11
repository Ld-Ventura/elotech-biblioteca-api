package com.teste.elotech.modulos.categoria.dto;

import org.junit.jupiter.api.Test;

import static com.teste.elotech.modulos.categoria.helper.CategoriaHelper.umaCategoria;
import static org.assertj.core.api.Assertions.assertThat;

class CategoriaResponseTest {

    @Test
    void of_deveRetornarCategoriaResponse_quandoChamado() {
        var categoria = umaCategoria();
        assertThat(CategoriaResponse.of(categoria))
            .extracting(CategoriaResponse::id, CategoriaResponse::nome)
            .contains(1, "Romance");
    }
}
