package com.teste.elotech.modulos.usuario.dto;

import com.teste.elotech.modulos.comum.utils.StringUtils;
import org.junit.jupiter.api.Test;

import static com.teste.elotech.modulos.usuario.helper.UsuairioHelper.umUsuario;
import static com.teste.elotech.modulos.usuario.helper.UsuairioHelper.umaListaDeUsuario;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.tuple;

class UsuarioResponseTest {

    @Test
    void of_deveCriarUmUsuarioResponse_quandoChamado() {
        var usuario = umUsuario();
        var response = UsuarioResponse.of(usuario);

        assertThat(response)
            .extracting(
                UsuarioResponse::id,
                UsuarioResponse::nome,
                UsuarioResponse::email,
                UsuarioResponse::telefone,
                usuarioResponse -> usuarioResponse.livroRecomendado().get()
            )
            .containsExactly(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getTelefone(),
                null
            );
    }

    @Test
    void of_deveConverterListaDeUsuariosParaResponse_quandoChamado() {
        var usuarios = umaListaDeUsuario();
        var primeiroUsuario = usuarios.get(0);

        var response = UsuarioResponse.of(usuarios);

        var segundoUsuario = usuarios.get(1);
        assertThat(response)
            .hasSize(2)
            .extracting(
                UsuarioResponse::id,
                UsuarioResponse::nome,
                UsuarioResponse::email,
                UsuarioResponse::telefone,
                UsuarioResponse::dataCadastro,
                usuarioResponse -> usuarioResponse.livroRecomendado().get()
            )
            .containsExactly(
                tuple(
                    primeiroUsuario.getId(),
                    primeiroUsuario.getNome(),
                    primeiroUsuario.getEmail(),
                    primeiroUsuario.getTelefone(),
                    StringUtils.localDateTimeToString(primeiroUsuario.getDataCadastro()),
                    null
                ),
                tuple(
                    segundoUsuario.getId(),
                    segundoUsuario.getNome(),
                    segundoUsuario.getEmail(),
                    segundoUsuario.getTelefone(),
                    StringUtils.localDateTimeToString(segundoUsuario.getDataCadastro()),
                    null
                )
            );
    }
}