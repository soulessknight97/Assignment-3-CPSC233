package rw.app;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
import javafx.scene.paint.Color;
import rw.battle.Battle;
import rw.util.Reader;
import rw.util.Writer;

import java.io.File;

public class MainController {

    //Store the data of editor
    private Battle battle;

    @FXML
    private TextField rowTextField;

    @FXML
    private TextField columnTextField;

    @FXML
    private AnchorPane showAnchorPane;

    @FXML
    private GridPane gridPane;

    @FXML
    private Label leftStatusOutput;

    /**
     * Set up the window state
     */
    @FXML
    public void initialize() {
    }

    /**
     *  this function gets the file from the chooseFile function in the Reader
     *  and loads the file in the loadBattle in the reader
     *  */
    @FXML
    public void loadFile(){


        //calling the chooseFile in Reader class
        File file = Reader.chooseFile();

        //if file is not null
        if(file != null){
            try {
                //calling the loadBattle function in the reader class
                battle = Reader.loadBattle(file);
            } catch (Exception e) {

                throw new RuntimeException("Error while loading file", e);
            }
        }

    }
    /**
     *  this function gets the file from the chooseSavedFile function in the writer
     *  and saves the file in the saveBattle in the writer
     *  */
    @FXML
    public void SaveFile(){

        //calling the chooseSavedFile in writer class
        File file = Writer.chooseSavedFile();
        //if file is not null
        if(file != null){
            try {
                //calling saveBattle in Writer class
                Writer.saveBattle(battle,file);
            } catch (Exception e) {
                throw new RuntimeException("Error while saving file", e);
            }

        }
    }
    /**
     *  this button is used to exit the GUI
     *  */
    @FXML
    public void QuitButton(){
        Platform.exit();
    }
    /**
     *  this function is used to display an alert pop up with information about the RobotWars
     *  */
    @FXML
    public void aboutButton(){

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("About");
        alert.setHeaderText("Message");
        alert.setContentText(" Author: Jonathan Hudson \n Student: Hamza Ata \n Email: hamza.ata@ucalgary.ca \n Version: v1.0 \n This is a Battle editor for PredaCons versus Maximals");
        alert.showAndWait();

    }
    /**
     *  this function creates a new Battle using the rowTextField and columnTextField and createNewBattle Button
     *  */
    @FXML
    public void createNewBattleButton() {

        try {
            int rows = 0;
            try {
                rows = Integer.parseInt(rowTextField.getText());
            } catch (NumberFormatException e) {
               leftStatusOutput.setTextFill(Color.RED);
               leftStatusOutput.setText("please enter a valid integer for a row");
               return;
            }
            int cols = 0;
            try {
                cols = Integer.parseInt(columnTextField.getText());
            } catch (NumberFormatException e) {
                leftStatusOutput.setTextFill(Color.RED);
                leftStatusOutput.setText("please enter a valid integer for a column");
                return;
            }

            // Initialize gridPane if it has not already been initialized
            if (gridPane == null) {
                gridPane = new GridPane();
            } else {
                gridPane.getChildren().clear(); // Clear any existing content in the grid
            }

            // Define the size for each TextField
            double textFieldSize = 30.0; // Or any other value that fits your design

            // Create the cells including the border
            for (int i = 0; i < rows + 2; i++) {
                for (int j = 0; j < cols + 2; j++) {
                    TextField textField = new TextField();

                    if (i == 0 || j == 0 || i == rows + 1 || j == cols + 1) {
                        textField.setText("#"); // Border
                    } else {
                        textField.setText("."); // Inside
                    }

                    textField.setPrefWidth(textFieldSize);
                    textField.setPrefHeight(textFieldSize);
                    textField.setAlignment(Pos.CENTER); // Center text


                    GridPane.setConstraints(textField, j, i);
                    gridPane.getChildren().add(textField);
                }
            }

            // Configure row/column constraints if you want equal sizing
            for (int i = 0; i < cols + 2; i++) {
                gridPane.getColumnConstraints().add(new ColumnConstraints(textFieldSize));
            }
            for (int i = 0; i < rows + 2; i++) {
                gridPane.getRowConstraints().add(new RowConstraints(textFieldSize));
            }

            showAnchorPane.getChildren().clear();
            showAnchorPane.getChildren().add(gridPane);

            leftStatusOutput.setTextFill(Color.GREEN);
            leftStatusOutput.setText("Grid created!");

        } catch (NumberFormatException e) {
            leftStatusOutput.setText("Rows and columns must be integers");
        }catch (Exception e){
            leftStatusOutput.setText("Error: " + e.getMessage());
        }
    }




}