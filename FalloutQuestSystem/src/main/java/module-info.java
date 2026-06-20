module com.example.falloutquestsystem {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.fasterxml.jackson.databind;


    opens com.example.falloutquestsystem to javafx.fxml;
    exports com.example.falloutquestsystem;
}