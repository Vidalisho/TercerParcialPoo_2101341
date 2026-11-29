package com.tercerparcial.tercerparcial;

public class Motocicleta extends Vehiculo {
    public Motocicleta(String placas, String marca, String modelo, int cajon) {
        super(placas, marca, modelo, cajon);
    }

    @Override
    public String getTipo() { return "MOTOCICLETA"; }

    // implementa el método abstracto de Vehiculo con la tarifa fija
    @Override
    public double calcularTarifa() { return 15; }
}
