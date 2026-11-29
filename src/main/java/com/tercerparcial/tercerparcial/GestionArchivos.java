package com.tercerparcial.tercerparcial;

import java.io.IOException;

public interface GestionArchivos {
    void guardar(String ruta) throws IOException;
    void cargar(String ruta) throws IOException;
}
