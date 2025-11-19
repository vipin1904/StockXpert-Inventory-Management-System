module com.inventory {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires com.mysql.cj;

    opens com.inventory to javafx.fxml;
    opens com.inventory.controller to javafx.fxml;
    opens com.inventory.model to javafx.base;  // Add this line

    exports com.inventory;
    exports com.inventory.controller;
}