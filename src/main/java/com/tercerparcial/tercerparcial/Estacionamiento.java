package com.tercerparcial.tercerparcial;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Estacionamiento implements GestionArchivos {
    private final Map<String, Vehiculo> vehiculos = new HashMap<>(); // clave = placas: búsqueda directa y sin repetidas
    private final List<String> errores = new ArrayList<>();
    private int cargados = 0; // cuenta solo los registros válidos de la última carga

    // 1) rango del cajón
    // 2) placas repetidas: el Map ya las indexa, containsKey lo resuelve
    // 3) cajón ocupado: hay que recorrer los valores porque la clave son las placas, no el cajón
    public void agregar(Vehiculo v) throws DatoInvalidoException {
        if (v.getCajon() < 1 || v.getCajon() > 10)
            throw new DatoInvalidoException("Cajón fuera de rango (1 a 10): " + v.getCajon());
        if (vehiculos.containsKey(v.getPlacas()))
            throw new DatoInvalidoException("Placas duplicadas: " + v.getPlacas());
        for (Vehiculo otro : vehiculos.values())
            if (otro.getCajon() == v.getCajon())
                throw new DatoInvalidoException("El cajón " + v.getCajon() + " ya está ocupado");
        vehiculos.put(v.getPlacas(), v);
    }

    public Vehiculo buscar(String placas) {
        return vehiculos.get(placas.trim().toUpperCase());
    }

    public Vehiculo retirar(String placas) {
        return vehiculos.remove(placas.trim().toUpperCase());
    }

    public Collection<Vehiculo> getVehiculos() { return vehiculos.values(); }
    public List<String> getErrores() { return errores; }
    public int getCargadosUltimaCarga() { return cargados; }

    @Override
    public void cargar(String ruta) throws IOException {
        errores.clear(); // cada carga empieza con la lista de errores limpia
        cargados = 0;
        List<String> lineas = Files.readAllLines(Paths.get(ruta)); // IOException sale hacia afuera
        for (int i = 0; i < lineas.size(); i++) {
            if (lineas.get(i).trim().isEmpty()) continue; // las líneas en blanco no cuentan como error
            // este try/catch está DENTRO del for: un registro malo se anota y el ciclo sigue con la siguiente línea
            try {
                agregar(crearVehiculo(lineas.get(i)));
                cargados++;
            } catch (DatoInvalidoException e) {
                errores.add("Línea " + (i + 1) + ": " + e.getMessage()); // i + 1 porque el índice empieza en 0 y las líneas se cuentan desde 1
            }
        }
    }

    // Formato: TIPO;PLACAS;MARCA;MODELO;CAJON
    private Vehiculo crearVehiculo(String linea) throws DatoInvalidoException {
        String[] c = linea.split(";", -1); // el -1 conserva los campos vacíos del final; sin él "A;B;C;D;" daría 4 campos en vez de 5
        // se revisa campo por campo que no estén vacíos antes de convertir nada
        if (c.length != 5)
            throw new DatoInvalidoException("Número incorrecto de campos (se esperaban 5, hay " + c.length + ")");
        for (String campo : c)
            if (campo.trim().isEmpty()) throw new DatoInvalidoException("Hay campos vacíos");

        int cajon;
        try {
            cajon = Integer.parseInt(c[4].trim()); // lanza NumberFormatException si el cajón no es número; se convierte en DatoInvalidoException
        } catch (NumberFormatException e) {
            throw new DatoInvalidoException("Cajón no numérico: " + c[4].trim());
        }
        return switch (c[0].trim().toUpperCase()) {
            case "AUTOMOVIL" -> new Automovil(c[1], c[2], c[3], cajon);
            case "MOTOCICLETA" -> new Motocicleta(c[1], c[2], c[3], cajon);
            default -> throw new DatoInvalidoException("Tipo desconocido: " + c[0].trim()); // cualquier tipo que no sea AUTOMOVIL o MOTOCICLETA cae aquí
        };
    }

    // mismo formato TIPO;PLACAS;MARCA;MODELO;CAJON para que cargar() pueda leer lo que guardar() escribió.
    @Override
    public void guardar(String ruta) throws IOException {
        List<String> lineas = new ArrayList<>();
        for (Vehiculo v : vehiculos.values())
            lineas.add(String.join(";", v.getTipo(), v.getPlacas(), v.getMarca(),
                    v.getModelo(), String.valueOf(v.getCajon())));
        Files.write(Paths.get(ruta), lineas);
    }
}