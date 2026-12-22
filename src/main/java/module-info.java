module com.example.bookapp {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.google.gson;


    opens bookapp to javafx.fxml, com.google.gson;
    exports bookapp;}