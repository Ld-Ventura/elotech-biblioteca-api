package com.teste.elotech.modulos.usuario.dto;

import com.teste.elotech.modulos.usuario.model.Usuario;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;

import static com.teste.elotech.modulos.comum.utils.StringUtils.localDateTimeToString;

public record UsuarioResponse(
    Integer id,
    String nome,
    String email,
    String telefone,
    String dataCadastro,
    AtomicReference<String> livroRecomendado
) {

    public static List<UsuarioResponse> of(List<Usuario> usuarios) {
        return usuarios
            .stream()
            .map(UsuarioResponse::of)
            .toList();
    }

    public static UsuarioResponse of(Usuario usuario) {
        return new UsuarioResponse(
            usuario.getId(),
            usuario.getNome(),
            usuario.getEmail(),
            usuario.getTelefone(),
            localDateTimeToString(usuario.getDataCadastro()),
            new AtomicReference<String>()
        );
    }
}