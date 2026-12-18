/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.iwish.controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputControl;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

/**
 * FXML Controller class
 *
 * @author Yasser
 */
public class RegisterController implements Initializable {

    @FXML
    private Label authHeadline1;
    @FXML
    private Label authHeadline2;
    @FXML
    private Label authHeadline3;
    @FXML
    private Region authArt;
    @FXML
    private VBox authForm;
    @FXML
    private Label authTitle;
    @FXML
    private Label authSubtitle;
    @FXML
    private TextField nameField;
    @FXML
    private TextField emailField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private PasswordField confirmPasswordField;
    @FXML
    private Button registerButton;
    @FXML
    private Label signInLink;
    @FXML
    private Label previewNote;
    @FXML
    private Label openDemoLink;
    @FXML
    private Label serverPreviewLink;
    @FXML
    private Label nameErrorLabel;
    @FXML
    private Label emailErrorLabel;
    @FXML
    private Label passwordErrorLabel;
    @FXML
    private Label confirmPasswordErrorLabel;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        setupClearOnType(nameField, nameErrorLabel);
        setupClearOnType(emailField, emailErrorLabel);
        setupClearOnType(passwordField, passwordErrorLabel);
        setupClearOnType(confirmPasswordField, confirmPasswordErrorLabel);
    }

    @FXML
    private void btnRegister(ActionEvent event) throws IOException {
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String password = passwordField.getText().trim();
        String confirmPassword = confirmPasswordField.getText().trim();
        boolean isValid = false;
        
        if (email.isEmpty() || !email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            setFieldError(emailField, emailErrorLabel, "Enter a valid email address.");
            isValid = false;
        }
        
        if (name.isEmpty() || name.length() < 3) {
            setFieldError(nameField, nameErrorLabel, "Enter a valid user name.");
            isValid = false;
        }
        
        if (password.isEmpty() || password.length() < 6) {
            setFieldError(passwordField, passwordErrorLabel, "Password must be at least 6 characters");
            isValid = false;
        }
        
        if (confirmPassword.isEmpty() || !password.equals(confirmPassword)) {
            setFieldError(confirmPasswordField, confirmPasswordErrorLabel, "Confirm password must be identical to password");
            isValid = false;
        }
        
        if (!isValid) return;
        
        Parent homeRoot = FXMLLoader.load(getClass().getResource("fxml/MyWishList.fxml"));
        Scene currentScene = passwordField.getScene();
        currentScene.setRoot(homeRoot);
    }

    private void setupClearOnType(TextInputControl field, Label errorLabel) {
        field.textProperty().addListener((obs, oldVal, newVal) -> {
            setFieldError(field, errorLabel, null);
        });
    }

    private void setFieldError(TextInputControl field, Label errorLabel, String message) {
        if (message != null && !message.isEmpty()) {
            if (!field.getStyleClass().contains("error-field")) {
                field.getStyleClass().add("error-field");
            }
            errorLabel.setText(message);
            errorLabel.setVisible(true);
            errorLabel.setManaged(true);
        } else {
            field.getStyleClass().remove("error-field");
            errorLabel.setVisible(false);
            errorLabel.setManaged(false);
        }
    }

}
