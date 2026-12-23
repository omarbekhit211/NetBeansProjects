package com.mycompany.mavenproject4;

import java.io.IOException;
import javafx.fxml.FXML;

public class SecondaryController {
   public void hellomethod(){
       System.out.println("Hello guys");
   }
    @FXML
    private void switchToPrimary() throws IOException {
        App.setRoot("primary");
    }
}