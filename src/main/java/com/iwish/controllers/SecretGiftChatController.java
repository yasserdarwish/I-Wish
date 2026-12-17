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
import javafx.scene.control.ProgressBar;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
/**
 * FXML Controller class
 *
 * @author Yasser
 */
public class SecretGiftChatController implements Initializable {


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
    private HBox chatCard;
    @FXML
    private VBox conversationList;
    @FXML
    private HBox convGift;
    @FXML
    private HBox convOmar;
    @FXML
    private HBox convNour;
    @FXML
    private Label chatTitle;
    @FXML
    private ProgressBar giftProgress;
    @FXML
    private Label giftPercent;
    @FXML
    private VBox messageStream;
    @FXML
    private VBox bubbleOmar;
    @FXML
    private VBox bubbleYou;
    @FXML
    private VBox bubbleNour;
    @FXML
    private TextField messageField;
    @FXML
    private Button sendButton;
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
}
