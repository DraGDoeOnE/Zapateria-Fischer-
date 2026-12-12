module com.example.zapateriafischer {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.example.zapateriafischer.controller to javafx.fxml;

    opens com.example.zapateriafischer to javafx.fxml;
    exports com.example.zapateriafischer;
}