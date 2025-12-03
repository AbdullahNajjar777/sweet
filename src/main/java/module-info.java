module com.example.sweet_shop {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires jdk.compiler;


    opens com.example.sweet_shop to javafx.fxml;
    exports com.example.sweet_shop;
}