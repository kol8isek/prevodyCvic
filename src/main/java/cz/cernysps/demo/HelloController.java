package cz.cernysps.demo;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.Random;

public class HelloController {

    private int cislo;

    @FXML
    private TextField deciField;

    @FXML
    private TextField hexaField;

    @FXML
    private Label vysledekLabel;

    @FXML
    private Label zadaniLabel;



    @FXML
    void onBtnVytvor(ActionEvent event) {

        Random random = new Random();

        cislo = random.nextInt(250);

        zadaniLabel.setText(String.valueOf(cislo));
    }
    @FXML
    void onBtnVyhodnot(ActionEvent event) {
        int deci, hexa, vysledek;


       vysledek = Integer.parseInt(String.valueOf(cislo),2);
        deci = Integer.parseInt(deciField.getText(),2);
        hexa = Integer.parseInt(hexaField.getText(), 16);


        if (vysledek == deci && vysledek == hexa){
            zadaniLabel.setText("2 správné řešení");

        } else if (vysledek == deci || vysledek == hexa) {
            zadaniLabel.setText("1 správné řešení");

        }else {
            zadaniLabel.setText("0 správných řešení");
        }

    }

}
