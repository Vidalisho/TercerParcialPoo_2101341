package com.tercerparcial.tercerparcial;

import java.io.IOException;

// contrato: cualquier clase que guarde/cargue archivos debe tener estos dos métodos
public interface GestionArchivos {
    // quien llame debe manejar los errores de lectura y escritura
    void guardar(String ruta) throws IOException;
    void cargar(String ruta) throws IOException;
}
