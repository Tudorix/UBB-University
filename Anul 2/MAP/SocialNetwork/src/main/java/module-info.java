module SocialNetwork {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    exports GUI;
    opens GUI to javafx.fxml;
    opens Domain to javafx.base;
}