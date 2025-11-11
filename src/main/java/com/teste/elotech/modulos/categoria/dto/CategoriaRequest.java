package com.teste.elotech.modulos.categoria.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CategoriaRequest(

    @NotBlank(message = "O nome é obrigatório")
    @Size(max = 30, message = "O nome da categoria deve ter no máximo 30 caracteres")
    String nome
) {
}
