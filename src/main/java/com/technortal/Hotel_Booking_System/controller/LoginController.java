package com.technortal.Hotel_Booking_System.controller;

import com.technortal.Hotel_Booking_System.Common.CommonUtil;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {

    private final String username = "Aurora";
    private final int password = 2002;

    @FXML
    private Label messageLabel;

    @FXML
    private PasswordField passwordField;

    @FXML
    private TextField usernameField;

    @FXML
    void loginBtnClicked(ActionEvent event) {

        String userName = usernameField.getText();
        String password = passwordField.getText();

        if (userName.isEmpty() || password.isEmpty()) {
            showMessage("Please enter username and password", false);
            return;
        }

        try {
            if (userName.equals(username) && password.equals(String.valueOf(this.password))) {

                showMessage("Login successful ✔", true);

                FXMLLoader fxmlLoader =
                        new FXMLLoader(getClass().getResource("/com/technortal/Hotel_Booking_System/Common/Home.fxml"));

                CommonUtil.getPrimaryStage()
                        .setScene(new Scene(fxmlLoader.load()));

            } else {
                showMessage("Invalid username or password", false);
            }
        } catch (Exception e) {
            showMessage("Unexpected error occurred", false);
            e.printStackTrace();
        }
    }

    private void showMessage(String message, boolean success) {
        messageLabel.setVisible(true);
        messageLabel.setText(message);

        if (success) {
            messageLabel.setStyle("-fx-text-fill: #27ae60;");
        } else {
            messageLabel.setStyle("-fx-text-fill: #e74c3c;");
        }
    }
}

