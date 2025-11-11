module cz.maceksps.aplikace2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens cz.maceksps.aplikace2 to javafx.fxml;
    exports cz.maceksps.aplikace2;
}