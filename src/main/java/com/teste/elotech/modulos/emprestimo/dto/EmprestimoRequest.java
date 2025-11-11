package com.teste.elotech.modulos.emprestimo.dto;

import jakarta.validation.constraints.NotNull;

public record EmprestimoRequest(

    @NotNull(message = "O Livro é obrigatório para fazer o Empréstimo")
    Integer idLivro,

    @NotNull(message = "O Usuário é obrigatório para fazer o Empréstimo")
    Integer idUsuario
) {
}
