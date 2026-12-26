module org.example.libraria {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens org.example.libraria to javafx.fxml;
    opens controller to javafx.fxml;
    exports org.example.libraria;
}