module com.example.fxshit {
    requires com.gluonhq.charm.glisten;
    requires com.gluonhq.attach.util;
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.desktop;
    requires jbcrypt;

    opens com.example.fxshit to javafx.fxml;
    exports com.example.fxshit;
}