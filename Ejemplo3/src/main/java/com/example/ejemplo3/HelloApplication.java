//Leer el salario de un trabajador, calcular el seguro social del 7% además darle un bono del 10% si su
// salario es menor a 12,000, 5% si es de 12,000 a 20,000 y un 3% si es mayor a 20,000.
package com.example.ejemplo3;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        VBox root = new VBox();
        root.setPadding(new Insets(30));
        root.setSpacing(10);


        Label lblSalario = new Label("Cual es tu salario");
        Label lblseguroSocial = new Label("Tu seguro social es:");
        Label lblBonos = new Label("Tu bonos es:");
        Label lblSalarioFinal = new Label("Este es tu salario final:");

        TextField tfSalario = new TextField();

        root.getChildren().addAll(lblSalario,tfSalario, lblseguroSocial,lblBonos,lblSalarioFinal );

        Button CalcularSalario = new Button("Calcular Salario Final");


        CalcularSalario.setOnAction(e -> {
            try {
                double salario = Double.parseDouble(tfSalario.getText());
                Double seguroSocial = salario * 0.07;

                Double PorcentajeBono;
                if (salario<12000){
                    PorcentajeBono = salario*0.1;
                }
                else if (salario>=12000 && salario<20000){
                    PorcentajeBono = salario*0.05;
                }
                else {
                    PorcentajeBono = salario*0.03;
                }
                double Bono = PorcentajeBono;
                double salarioFinal=salario+Bono-seguroSocial;

                lblseguroSocial.setText("Tu Seguro es de: "+seguroSocial+"C$");
                lblBonos.setText("Tu Bono es de: "+Bono+"C$");
                lblSalarioFinal.setText("Tu Salario Final es de: "+salarioFinal+"C$");

            }
            catch (NumberFormatException ex) {

            }
        });
        root.getChildren().add(CalcularSalario);


        Scene scene = new Scene(root, 300, 300);
        stage.setScene(scene);
        stage.setTitle("Calcular Seguro Social");
        stage.show();
    }
}
