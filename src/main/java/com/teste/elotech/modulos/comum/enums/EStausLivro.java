package com.teste.elotech.modulos.comum.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum EStausLivro {

    DISPONIVEL("Disponível"),
    INDISPONIVEL("Indisponível");

    private String descricao;

}
