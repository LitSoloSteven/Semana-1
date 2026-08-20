package com.example.ejemplo0;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {
    @FXML
    private Label lblEnviado;
    @FXML
    private TextField tfFirstName;

    @FXML
    private TextField tfLastName;
    @FXML
    private TextField tfEmail;
    @FXML
    private TextField tfNumber;
    @FXML
    private TextField tfCIF;

    @FXML
    protected void onHelloButtonClick() {
        lblEnviado.setText("Enviado");

    }
}
