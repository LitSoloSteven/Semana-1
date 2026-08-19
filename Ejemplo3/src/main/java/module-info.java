module com.example.ejemplo3 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.ejemplo3 to javafx.fxml;
    exports com.example.ejemplo3;
}