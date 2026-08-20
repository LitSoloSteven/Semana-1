module com.example.ejemplo4 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.ejemplo4 to javafx.fxml;
    exports com.example.ejemplo4;
}