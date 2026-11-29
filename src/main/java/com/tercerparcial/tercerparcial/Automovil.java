package com.tercerparcial.tercerparcial;

public class Automovil extends Vehiculo {
    public Automovil(String placas, String marca, String modelo, int cajon) {
        super(placas, marca, modelo, cajon);
    }

    @Override
    public String getTipo() { return "AUTOMOVIL"; }

    @Override
    public double calcularTarifa() { return 30; }
}
