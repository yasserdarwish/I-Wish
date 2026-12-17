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
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
/**
 * FXML Controller class
 *
 * @author Yasser
 */
public class NotificationsController implements Initializable {


    @FXML
    private Label topbarTitle;
    @FXML
    private StackPane bellButton;
    @FXML
    private Label topAvatar;
    @FXML
    private ScrollPane contentScroll;
    @FXML
    private Label pageTitle;
    @FXML
    private Label pageSubtitle;
    @FXML
    private Button markAllReadButton;
    @FXML
    private Label filterChip0;
    @FXML
    private Label filterChip1;
    @FXML
    private Label filterChip2;
    @FXML
    private VBox notificationList;
    @FXML
    private VBox notifSurprise;
    @FXML
    private Label newTagSurprise;
    @FXML
    private Button dismissSurprise;
    @FXML
    private Label notifTitleSurprise;
    @FXML
    private Button actionSurprise;
    @FXML
    private VBox notifFunded;
    @FXML
    private Label newTagFunded;
    @FXML
    private Button dismissFunded;
    @FXML
    private Label notifTitleFunded;
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
}
