module org.example {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.airline to javafx.fxml;
    exports com.airline;
}
