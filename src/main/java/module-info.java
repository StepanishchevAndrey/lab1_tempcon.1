module com.tempconv.lab1_tempconv{
    requires javafx.controls;
    requires javafx.fxml;


    opens com.tempconv to javafx.fxml;
    exports com.tempconv;
}