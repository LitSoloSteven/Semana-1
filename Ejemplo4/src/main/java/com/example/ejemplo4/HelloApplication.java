//Leer el salario de n cantidad de empleados, calcular el salario mas alto, mas bajo, el promedio de salarios
// y la moda.
package com.example.ejemplo4;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.Collections;

public class HelloApplication extends Application {

    private ArrayList<Double> listaSalarios = new ArrayList<>();

    @Override
    public void start(Stage stage) {
        VBox root = new VBox();
        root.setSpacing(10);
        root.setPadding(new Insets(30));

        HBox btnBox = new HBox();
        btnBox.setSpacing(10);
        btnBox.setPadding(new Insets(10));

        Label lblSalarioEmpleado = new Label("Agregar salario de empleado");
        TextField tfSalarioEmpleado = new TextField();
        tfSalarioEmpleado.setPromptText("Ej. 10000");

        Label lblResultados = new Label("Los resultados aparecerán aquí.");

        Button btnAgregarSalarioEmpleado = new Button("Agregar a la lista");
        Button btnSalarioAlto = new Button("Más alto");
        Button btnSalarioBajo = new Button("Más bajo");
        Button btnCalcularPromedio = new Button("Promedio");
        Button btnModa = new Button("Moda");


        btnAgregarSalarioEmpleado.setOnAction(e -> {
            try {
                double salario = Double.parseDouble(tfSalarioEmpleado.getText());
                listaSalarios.add(salario);
                lblResultados.setText("Salario de " + salario + " agregado. Total registrados: " + listaSalarios.size());
                tfSalarioEmpleado.clear();
            } catch (NumberFormatException ex) {
                lblResultados.setText("Error: Ingresa un número válido.");
            }
        });


        btnSalarioAlto.setOnAction(e -> {
            if (!listaSalarios.isEmpty()) {
                double maximo = Collections.max(listaSalarios);
                lblResultados.setText("El salario más alto es: " + maximo);
            } else {
                lblResultados.setText("Aún no hay salarios registrados.");
            }
        });


        btnSalarioBajo.setOnAction(e -> {
            if (!listaSalarios.isEmpty()) {
                double minimo = Collections.min(listaSalarios);
                lblResultados.setText("El salario más bajo es: " + minimo);
            } else {
                lblResultados.setText("Aún no hay salarios registrados.");
            }
        });


        btnCalcularPromedio.setOnAction(e -> {
            if (!listaSalarios.isEmpty()) {
                double suma = 0;
                for (double s : listaSalarios) {
                    suma += s;
                }
                double promedio = suma / listaSalarios.size();
                lblResultados.setText("El promedio de los salarios es: " + promedio);
            } else {
                lblResultados.setText("Aún no hay salarios registrados.");
            }
        });


        btnModa.setOnAction(e -> {
            if (!listaSalarios.isEmpty()) {
                double moda = 0;
                int maximaRepeticion = 0;

                for (int i = 0; i < listaSalarios.size(); i++) {
                    int repeticiones = 0;
                    for (int j = 0; j < listaSalarios.size(); j++) {
                        if (listaSalarios.get(j).equals(listaSalarios.get(i))) {
                            repeticiones++;
                        }
                    }
                    if (repeticiones > maximaRepeticion) {
                        maximaRepeticion = repeticiones;
                        moda = listaSalarios.get(i);
                    }
                }

                if (maximaRepeticion > 1) {
                    lblResultados.setText("La moda es: " + moda + " (Se repite " + maximaRepeticion + " veces).");
                } else {
                    lblResultados.setText("No hay moda. Todos los salarios son diferentes.");
                }

            } else {
                lblResultados.setText("Aún no hay salarios registrados.");
            }
        });



        btnBox.getChildren().addAll(btnSalarioAlto, btnSalarioBajo, btnCalcularPromedio, btnModa);


        root.getChildren().addAll(
                lblSalarioEmpleado,
                tfSalarioEmpleado,
                btnAgregarSalarioEmpleado,
                btnBox,
                lblResultados
        );

        Scene scene = new Scene(root, 600, 300);
        stage.setScene(scene);
        stage.setTitle("Ejemplo 4 - Estadísticas de Salarios");
        stage.show();
    }

}