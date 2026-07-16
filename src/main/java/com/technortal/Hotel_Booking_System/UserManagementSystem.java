package com.technortal.Hotel_Booking_System;

import com.technortal.Hotel_Booking_System.Common.CommonUtil;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;
import java.io.InputStream;

public class UserManagementSystem extends Application {

    public UserManagementSystem(){};
    public UserManagementSystem(String ...args){
        launch();
    }
    @Override
    public void start(Stage stage) throws IOException {
        InputStream imageStream = getClass().getResourceAsStream("Image/Logo.png");
        Image image = new Image(imageStream);
        stage.getIcons().add(image);
       new  CommonUtil(stage);

       Scene scene = new Scene(CommonUtil.LoadFxmlLayout("login.fxml."));
       CommonUtil.getPrimaryStage().setTitle("Hotel booking system");
       CommonUtil.getPrimaryStage().setResizable(false);
        CommonUtil.getPrimaryStage().setScene(scene);
        CommonUtil.getPrimaryStage().show();
  }



}