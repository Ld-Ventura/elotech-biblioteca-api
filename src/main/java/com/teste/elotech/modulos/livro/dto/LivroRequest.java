package com.teste.elotech.modulos.livro.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record LivroRequest(
    @NotBlank(message = "O título é obrigatório")
    @Size(max = 120, message = "O título deve ter no máximo 120 caracteres")
    String titulo,

    @NotBlank(message = "O nome do autor é obrigatório")
    @Size(max = 100, message = "O nome do autor deve ter no máximo 100 caracteres")
    String autor,

    @NotBlank(message = "O ISBN é obrigatório")
    @Size(max = 13, message = "O ISBN deve ter no máximo 13 caracteres")
    String isbn,

    @NotNull(message = "A data da publicação é obrigatória")
    @JsonFormat(pattern = "dd/MM/yyyy")
    LocalDate dataPublicacao,

    @NotNull(message = "A categoria é obrigatória")
    Integer categoriaId
){

}
