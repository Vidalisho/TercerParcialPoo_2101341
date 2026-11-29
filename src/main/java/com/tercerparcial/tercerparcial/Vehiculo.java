package com.tercerparcial.tercerparcial;

public abstract class Vehiculo {
    private final String placas;
    private final String marca;
    private final String modelo;
    private final int cajon;

    public Vehiculo(String placas, String marca, String modelo, int cajon) {
        // trim para quitar los espacios en blanco al inicio y al final del texto
        this.placas = placas.trim().toUpperCase();
        this.marca = marca.trim();
        this.modelo = modelo.trim();
        this.cajon = cajon;
    }

    public String getPlacas() { return placas; }
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public int getCajon() { return cajon; }

    // Nombre del tipo asi como se escribe en el archivo de texto
    public abstract String getTipo();

    public abstract double calcularTarifa();

    // llama a calcularTarifa(): aquí se ve el polimorfismo, cada subclase responde su tarifa
    @Override
    public String toString() {
        return String.format("%s | Placas: %s | %s %s | Cajón: %d | Tarifa: $%.2f",
                getTipo(), placas, marca, modelo, cajon, calcularTarifa());
    }
}
