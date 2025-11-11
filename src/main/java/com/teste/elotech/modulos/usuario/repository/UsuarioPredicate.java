package com.teste.elotech.modulos.usuario.repository;

import com.teste.elotech.config.infra.PredicateBase;
import com.teste.elotech.modulos.usuario.model.QUsuario;

import java.time.LocalDate;
import java.time.LocalTime;

public class UsuarioPredicate extends PredicateBase {

    public UsuarioPredicate comNome(String nome) {
        if (nome != null) {
            builder.and(QUsuario.usuario.nome.containsIgnoreCase(nome));
        }
        return this;
    }

    public UsuarioPredicate comEmail(String email) {
        if (email != null) {
            builder.and(QUsuario.usuario.email.containsIgnoreCase(email));
        }
        return this;
    }

    public UsuarioPredicate comDataCadastroEntre(LocalDate dataInicio, LocalDate dataFim) {
        if (dataInicio != null && dataFim != null) {
            builder.and(QUsuario.usuario.dataCadastro.between(
                dataFim.atStartOfDay(),
                dataInicio.atTime(LocalTime.MAX))
            );
        }
        return this;
    }
}
