package com.example.icsr;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class WelcomeController {
    private Stage stage;
    private Scene admin;
    private Scene user;

    @FXML
    public void adminScene(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("AdminLoginPage.fxml"));
        stage =(Stage)((Node)event.getSource()).getScene().getWindow();
        admin  = new Scene(fxmlLoader.load(), 320, 240);
        stage.setTitle("Admin Login");
        stage.setWidth(800);
        stage.setHeight(550);
        stage.setScene(admin);
        stage.show();
    }
    public void userScene(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("UserLoginPage.fxml"));
        stage =(Stage)((Node)event.getSource()).getScene().getWindow();
        user  = new Scene(fxmlLoader.load(), 320, 240);
        stage.setTitle("User Login");
        stage.setWidth(800);
        stage.setHeight(550);
        stage.setScene(user);
        stage.show();
    }
}
