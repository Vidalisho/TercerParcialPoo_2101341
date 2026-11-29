package com.tercerparcial.tercerparcial;

// Excepción para registros inválidos
public class DatoInvalidoException extends Exception {
    public DatoInvalidoException(String motivo) {
        super(motivo);
    }
}
