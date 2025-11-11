module cz.cernysps.demo {
    requires javafx.controls;
    requires javafx.fxml;


    opens cz.cernysps.demo to javafx.fxml;
    exports cz.cernysps.demo;
}