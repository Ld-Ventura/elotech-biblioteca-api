package com.teste.elotech.modulos.usuario.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

import static com.teste.elotech.modulos.usuario.helper.UsuairioHelper.outroUsuarioRequest;
import static com.teste.elotech.modulos.usuario.helper.UsuairioHelper.umUsuarioRequest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.BDDAssertions.within;

class UsuarioTest {

    @Test
    void of_deveCriarUsuario_quandoChamadoComDadosValidos() {
        var request = umUsuarioRequest();

        var usuario = Usuario.of(request);
        assertThat(usuario)
            .extracting(Usuario::getNome,
                Usuario::getEmail,
                Usuario::getTelefone)
            .containsExactly("Usuario Um", "test@email.com", "44999999999");

        assertThat(LocalDateTime.now())
            .isCloseTo(usuario.getDataCadastro(), within(1, ChronoUnit.MINUTES));
    }

    @Test
    void atualizar_deveAtualizarUsuario_quandoChamadoComDadosValidos() {
        var usuario = Usuario.of(umUsuarioRequest());
        var novoRequest = outroUsuarioRequest();

        usuario.atualizar(novoRequest);

        assertThat(usuario)
            .extracting(Usuario::getNome,
                Usuario::getEmail,
                Usuario::getTelefone)
            .containsExactly(
                "Usuario Dois", "testdois@email.com", "4388885555");
    }
}