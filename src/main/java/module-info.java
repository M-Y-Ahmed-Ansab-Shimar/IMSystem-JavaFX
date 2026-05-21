module com.shimar.inventory_management_system {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.shimar.inventory_management_system to javafx.fxml;
    exports com.shimar.inventory_management_system;
}