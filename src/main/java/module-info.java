module com.example.hellogit {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.hellogit to javafx.fxml;
    exports com.example.hellogit;
}