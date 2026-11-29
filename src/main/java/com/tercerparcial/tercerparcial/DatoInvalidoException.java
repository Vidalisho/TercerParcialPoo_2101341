package com.tercerparcial.tercerparcial;

// Excepción para registros inválidos
// extends Exception y no RuntimeException para obligar a capturarla: así ningún registro malo pasa sin manejarse
public class DatoInvalidoException extends Exception {
    public DatoInvalidoException(String motivo) {
        super(motivo);
    }
}
