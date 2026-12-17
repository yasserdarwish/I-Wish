/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.iwish.controllers;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
/**
 * FXML Controller class
 *
 * @author Yasser
 */
public class RegisterValidationController implements Initializable {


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
    private Label nameFieldError;
    @FXML
    private TextField emailField;
    @FXML
    private Label emailFieldError;
    @FXML
    private PasswordField passwordField;
    @FXML
    private Label passwordFieldError;
    @FXML
    private PasswordField confirmPasswordField;
    @FXML
    private Label confirmPasswordFieldError;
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
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
}
