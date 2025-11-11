package com.teste.elotech.modulos.comum.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum EStatusEmprestimo {

    ABERTO("Aberto"),
    ATRASADO("Atrasado"),
    ENTREGUE("Entregue");

    private String descricao;

}
