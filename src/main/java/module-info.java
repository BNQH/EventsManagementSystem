module com.example.icsr {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.icsr to javafx.fxml;
    exports com.example.icsr;
}