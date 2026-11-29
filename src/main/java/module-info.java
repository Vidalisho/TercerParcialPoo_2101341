module com.tercerparcial.tercerparcial {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.tercerparcial.tercerparcial to javafx.fxml;
    exports com.tercerparcial.tercerparcial;
}
