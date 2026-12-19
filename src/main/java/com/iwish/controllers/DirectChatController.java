/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.iwish.controllers;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import com.iwish.network.ChatClient;
/**
 * FXML Controller class
 *
 * @author Yasser
 */
public class DirectChatController implements Initializable {

    @FXML
    private Label topbarTitle;
    @FXML
    private StackPane bellButton;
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
    private Label chatStatus;
    @FXML
    private VBox messageStream;
    @FXML
    private VBox bubbleOmar;
    @FXML
    private TextField messageField;
    @FXML
    private Button sendButton;
    @FXML
    private Label senderInitials;
    @FXML
    private Label giftName;
    @FXML
    private Label receiverName;
    @FXML
    private Label Receiver2Name;
    @FXML
    private Label receiverNameTitle;
    @FXML
    private Label receiverNameChat;
    @FXML
    private Label message;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void send(ActionEvent event) {
          String message = messageField.getText();

    if (!message.isBlank()) {
       // ChatClient.sendMessage(receiverId, message);
    }
         messageField.clear();
    }
    
}
