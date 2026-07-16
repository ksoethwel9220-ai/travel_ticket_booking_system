package com.technortal.Hotel_Booking_System.Common;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

import javafx.stage.Stage;

import java.io.IOException;

public class CommonUtil {
    private static Stage primaryStage;

    public CommonUtil(Stage primaryStage){
        this.primaryStage =  primaryStage;
    }

    public static Stage getPrimaryStage() {
        return primaryStage;
    }

    public static void Resizable(boolean isResizable){
            primaryStage.setResizable(isResizable);
    }

    public static Parent LoadFxmlLayout(String fxml){
        FXMLLoader fxmlLoader = new FXMLLoader(CommonUtil.class.getResource(fxml));
        try {
            return fxmlLoader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


}
