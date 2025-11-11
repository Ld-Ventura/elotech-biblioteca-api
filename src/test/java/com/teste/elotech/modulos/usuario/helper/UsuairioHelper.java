package com.teste.elotech.modulos.usuario.helper;

import com.teste.elotech.modulos.usuario.dto.UsuarioFiltros;
import com.teste.elotech.modulos.usuario.dto.UsuarioRequest;
import com.teste.elotech.modulos.usuario.dto.UsuarioResponse;
import com.teste.elotech.modulos.usuario.model.Usuario;

import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public class UsuairioHelper {

    public static UsuarioRequest umUsuarioRequest() {
        return new UsuarioRequest("Usuario Um",
            "test@email.com",
            "44999999999");
    }

    public static UsuarioRequest outroUsuarioRequest() {
        return new UsuarioRequest("Usuario Dois",
            "testdois@email.com",
            "4388885555");
    }

    public static UsuarioResponse umUsuarioResponse() {
        return new UsuarioResponse(1,
            "Test User",
            "test@email.com",
            "4388885555",
            "23/04/2025",
            new AtomicReference<String>());
    }

    public static UsuarioFiltros umUsuarioFiltro(boolean buscarRecomendacoes) {
        return new UsuarioFiltros("Test User",
            "test@email.com",
            LocalDate.of(2025, 4, 15),
            LocalDate.of(2025, 4, 23),
            buscarRecomendacoes);
    }

    public static Usuario umUsuario() {
        var usuario = Usuario.of(umUsuarioRequest());
        usuario.setId(1);
        return usuario;
    }

    public static Usuario outroUsuario() {
        var usuario = Usuario.of(outroUsuarioRequest());
        usuario.setId(2);
        return usuario;
    }

    public static List<Usuario> umaListaDeUsuario() {
        return List.of(umUsuario(), outroUsuario());
    }
}
