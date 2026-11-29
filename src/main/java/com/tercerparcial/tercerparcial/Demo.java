package com.tercerparcial.tercerparcial;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

// Demostración en consola del polimorfismo y recuperación en una nueva instancia
public class Demo {
    public static void main(String[] args) {
        // Polimorfismo con las referencias de tipo Vehiculo
        List<Vehiculo> lista = new ArrayList<>();
        lista.add(new Automovil("ABC123", "Toyota", "Corolla", 1));
        lista.add(new Motocicleta("MOT456", "Honda", "CB190", 2));
        for (Vehiculo v : lista) {
            System.out.println(v.getTipo() + " -> tarifa $" + v.calcularTarifa());
        }

        // Guardar y recuperar en una nueva instancia
        try {
            Estacionamiento e1 = new Estacionamiento();
            e1.cargar("vehiculos.txt");
            System.out.println("Cargados: " + e1.getCargadosUltimaCarga());
            for (String err : e1.getErrores()) System.out.println("  " + err);
            e1.guardar("vehiculos_guardados.txt");

            // e2 es una instancia nueva y vacía: si recupera los vehículos, el guardado funciona
            Estacionamiento e2 = new Estacionamiento();
            e2.cargar("vehiculos_guardados.txt");
            System.out.println("Recuperados en nueva instancia:");
            for (Vehiculo v : e2.getVehiculos()) System.out.println("  " + v);
        } catch (IOException e) {
            System.out.println("Error de archivo: " + e.getMessage());
        }
    }
}
