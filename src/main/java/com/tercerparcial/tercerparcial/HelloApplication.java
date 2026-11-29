package com.tercerparcial.tercerparcial;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;

public class HelloApplication extends Application {
    private static final String ARCHIVO_GUARDADO = "vehiculos_guardados.txt";

    private final Estacionamiento estacionamiento = new Estacionamiento();
    private final TextField txtPlacas = new TextField();
    private final TextArea txtSalida = new TextArea();

    @Override
    public void start(Stage stage) {
        txtPlacas.setPromptText("Placas");
        txtSalida.setEditable(false);
        txtSalida.setPrefRowCount(18);
        VBox.setVgrow(txtSalida, Priority.ALWAYS);

        Button btnCargar = new Button("Cargar archivo");
        Button btnCargarGuardados = new Button("Cargar guardados");
        Button btnMostrar = new Button("Mostrar vehículos");
        Button btnBuscar = new Button("Buscar");
        Button btnRetirar = new Button("Retirar");
        Button btnGuardar = new Button("Guardar archivo");

        btnCargar.setOnAction(e -> cargar("vehiculos.txt"));
        btnCargarGuardados.setOnAction(e -> cargar("vehiculos_guardados.txt"));
        btnMostrar.setOnAction(e -> mostrar());
        btnBuscar.setOnAction(e -> buscar());
        btnRetirar.setOnAction(e -> retirar());
        btnGuardar.setOnAction(e -> guardar());

        HBox fila1 = new HBox(8, new Label("Placas:"), txtPlacas, btnBuscar, btnRetirar);
        HBox fila2 = new HBox(8, btnCargar, btnCargarGuardados, btnMostrar, btnGuardar);

        VBox root = new VBox(10, fila1, fila2, txtSalida);
        root.setPadding(new Insets(12));

        stage.setTitle("Estacionamiento");
        stage.setScene(new Scene(root, 760, 460));
        stage.show();
    }

    // el mismo método sirve para vehiculos.txt y vehiculos_guardados.txt, solo cambia la ruta
    private void cargar(String ruta) {
        try {
            estacionamiento.cargar(ruta);
            StringBuilder sb = new StringBuilder();
            sb.append("Vehículos cargados: ").append(estacionamiento.getCargadosUltimaCarga()).append("\n");
            if (estacionamiento.getErrores().isEmpty()) {
                sb.append("Sin errores de validación.");
            } else {
                sb.append("Registros omitidos:\n");
                for (String err : estacionamiento.getErrores()) sb.append("  - ").append(err).append("\n");
            }
            txtSalida.setText(sb.toString());
        } catch (IOException ex) { // error de archivo, distinto de los errores de validación que vienen en getErrores()
            txtSalida.setText("Error de lectura del archivo: " + ex.getMessage());
        }
    }

    private void mostrar() {
        if (estacionamiento.getVehiculos().isEmpty()) {
            txtSalida.setText("No hay vehículos en el estacionamiento.");
            return;
        }
        StringBuilder sb = new StringBuilder();
        // Polimorfismo: cada Vehiculo calcula su propia tarifa
        for (Vehiculo v : estacionamiento.getVehiculos()) sb.append(v).append("\n");
        txtSalida.setText(sb.toString());
    }

    private void buscar() {
        String placas = txtPlacas.getText().trim();
        if (placas.isEmpty()) {
            txtSalida.setText("Escribe unas placas."); // si el TextField está vacío se avisa y se sale con return, sin tocar el estacionamiento
            return;
        }
        Vehiculo v = estacionamiento.buscar(placas);
        txtSalida.setText(v == null ? "No se encontró el vehículo con placas " + placas.toUpperCase() : v.toString());
    }

    private void retirar() {
        String placas = txtPlacas.getText().trim();
        if (placas.isEmpty()) {
            txtSalida.setText("Escribe unas placas."); // si el TextField está vacío se avisa y se sale con return, sin tocar el estacionamiento
            return;
        }
        Vehiculo v = estacionamiento.retirar(placas);
        txtSalida.setText(v == null
                ? "No se encontró el vehículo con placas " + placas.toUpperCase()
                : "Vehículo retirado:\n" + v + "\nTarifa a cobrar: $" + v.calcularTarifa());
    }

    private void guardar() {
        try {
            // ARCHIVO_GUARDADO es constante para no escribir el nombre en varios lados
            estacionamiento.guardar(ARCHIVO_GUARDADO);
            txtSalida.setText("Guardado en " + new File(ARCHIVO_GUARDADO).getAbsolutePath());
        } catch (IOException ex) {
            txtSalida.setText("Error de escritura del archivo: " + ex.getMessage());
        }
    }
}
