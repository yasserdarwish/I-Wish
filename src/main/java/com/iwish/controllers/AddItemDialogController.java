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
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
/**
 * FXML Controller class
 *
 * @author Yasser
 */
public class AddItemDialogController implements Initializable {


    @FXML
    private VBox dialogCard;
    @FXML
    private Label dialogTitle;
    @FXML
    private Button closeButton;
    @FXML
    private Label dialogSubtitle;
    @FXML
    private TextField itemSearchField;
    @FXML
    private Label filterChip0;
    @FXML
    private Label filterChip1;
    @FXML
    private Label filterChip2;
    @FXML
    private Label filterChip3;
    @FXML
    private Label filterChip4;
    @FXML
    private GridPane itemGrid;
    @FXML
    private HBox itemHeadphones;
    @FXML
    private Label stateHeadphones;
    @FXML
    private HBox itemBackpack;
    @FXML
    private Label stateBackpack;
    @FXML
    private HBox itemLamp;
    @FXML
    private Label stateLamp;
    @FXML
    private HBox itemBooks;
    @FXML
    private Label stateBooks;
    @FXML
    private HBox itemWatch;
    @FXML
    private Button addWatch;
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
}
