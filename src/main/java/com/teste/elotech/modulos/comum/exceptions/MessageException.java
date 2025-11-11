package com.teste.elotech.modulos.comum.exceptions;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MessageException {

    private String message;
    private String field;

    public MessageException(String message) {
        this.message = message;
    }
}
