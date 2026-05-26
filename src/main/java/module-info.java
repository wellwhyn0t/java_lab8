module p2pvoice.java_lab8 {
    requires javafx.controls;
    requires javafx.fxml;


    opens p2pvoice.java_lab8 to javafx.fxml;
    exports p2pvoice.java_lab8;
}