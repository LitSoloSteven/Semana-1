module com.example.ejemplo0 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.ejemplo0 to javafx.fxml;
    exports com.example.ejemplo0;
}