package com.example.icsr;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginController {
    @FXML
    private TextField un;
    @FXML
    private TextField pw;
    @FXML
    private Text wl;

    private Stage stage;
    private Scene ad;
    private Scene welc;

    public void adminsscene(ActionEvent actionEvent) throws IOException {
        if (isAdminUser()) {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("ADDING EVENT Edited.fxml"));
            stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            ad = new Scene(fxmlLoader.load(), 320, 240);
            stage.setTitle("Admin dashboard");
            stage.setWidth(800);
            stage.setHeight(550);
            stage.setScene(ad);
            stage.show();
        } else {
            wl.setText("Incorrect username or password");
        }
    }

    public void welcscene(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("WelcomePage.fxml"));
        stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        welc = new Scene(fxmlLoader.load(), 320, 240);
        stage.setTitle("Event App");
        stage.setWidth(800);
        stage.setHeight(600);
        stage.setScene(welc);
        stage.show();
    }

    public void usersscene(ActionEvent actionEvent) throws IOException {
        if (isUser()) {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("UserBookingPage.fxml"));
            stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            ad = new Scene(fxmlLoader.load(), 320, 240);
            stage.setTitle("User dashboard");
            stage.setWidth(800);
            stage.setHeight(550);
            stage.setScene(ad);
            stage.show();
            AppPaths.clearCartFile();
        } else {
            wl.setText("Incorrect username or password");
        }
    }

    private boolean isAdminUser() {
        String username = un.getText().trim().toLowerCase();
        String password = pw.getText().trim();
        return (username.equals("hussam") && password.equals("202278360"))
                || (username.equals("bader") && password.equals("202274680"));
    }

    private boolean isUser() {
        String username = un.getText().trim().toLowerCase();
        String password = pw.getText().trim();
        return (username.equals("hussam") && password.equals("202278360"))
                || (username.equals("bader") && password.equals("202274680"))
                || (username.equals("mustafa") && password.equals("1234"));
    }
}
