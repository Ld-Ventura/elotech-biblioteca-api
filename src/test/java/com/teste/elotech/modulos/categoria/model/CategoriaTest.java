package com.teste.elotech.modulos.categoria.model;

import com.teste.elotech.modulos.categoria.dto.CategoriaRequest;
import org.junit.jupiter.api.Test;

import static com.teste.elotech.modulos.categoria.helper.CategoriaHelper.umaCategoria;
import static org.assertj.core.api.Assertions.assertThat;


class CategoriaTest {

    @Test
    void of_deveRetornarCategoria_quandoChamado() {
        var categoria = Categoria.of("Romance");
        assertThat(categoria)
            .extracting(Categoria::getNome)
            .isEqualTo("Romance");
    }

    @Test
    void atualizar_deveAtualizarCategoria_quandoChamado() {
        var categoria = umaCategoria();

        assertThat(categoria)
            .extracting(Categoria::getNome)
            .isEqualTo("Romance");

        categoria.atualizar(new CategoriaRequest("Terror"));

        assertThat(categoria)
            .extracting(Categoria::getNome)
            .isEqualTo("Terror");
    }
}
