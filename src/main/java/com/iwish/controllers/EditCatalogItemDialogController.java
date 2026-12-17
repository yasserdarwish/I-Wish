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
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
/**
 * FXML Controller class
 *
 * @author Yasser
 */
public class EditCatalogItemDialogController implements Initializable {


    @FXML
    private VBox dialogCard;
    @FXML
    private Label dialogTitle;
    @FXML
    private Button closeButton;
    @FXML
    private TextField itemNameField;
    @FXML
    private ComboBox<?> itemCategoryCombo;
    @FXML
    private TextField itemPriceField;
    @FXML
    private TextField itemImageField;
    @FXML
    private Button saveButton;
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
}
