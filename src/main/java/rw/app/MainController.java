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
    @FXML
    private Label rightStatusOutput;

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

        //initiating an alert with type information
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        //setting the title
        alert.setTitle("About");
        //setting the message as in the instructions
        alert.setHeaderText("Message");
        //setting the information
        alert.setContentText(" Author: Jonathan Hudson \n Student: Hamza Ata \n Email: hamza.ata@ucalgary.ca \n Version: v1.0 \n This is a Battle editor for PredaCons versus Maximals");
        //making the alert show up and wait until ok is clicked
        alert.showAndWait();

    }
    /**
     *  this function creates a new Battle using the rowTextField and columnTextField and createNewBattle Button
     *  it also uses leftStatusOutput to do error checking
     *
     *  */
    @FXML
    public void createNewBattleButton() {

        //initiating variables
        int rows = 0;
        int cols = 0;

        //adding everything in a try catch block for error checking
        try {

            //here i tried parsing the row Int and display any error in LeftStatusOutput in Red color
            try {
                rows = Integer.parseInt(rowTextField.getText());
            } catch (NumberFormatException e) {
               leftStatusOutput.setTextFill(Color.RED);
               leftStatusOutput.setText("please enter a valid integer for a row");
               return;
            }
            //here i tried parsing the column Int and display any error in LeftStatusOutput in Red color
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
                // Clear any existing content in the grid
                gridPane.getChildren().clear();
            }

            // Setting the size of each text field as 30.0
            double textFieldSize = 30.0;

            // Create the text Field boxes and inserting "#" or "."
            for (int outer = 0; outer < rows + 2; outer++) {
                for (int inner = 0; inner < cols + 2; inner++) {
                    TextField textField = new TextField();

                    if (outer == 0 || inner == 0 || outer == rows + 1 || inner == cols + 1) {
                        // Set border
                        textField.setText("#");
                    } else {
                        // Inside the grid
                        textField.setText(".");
                    }

                    //putting the width and height of the textField as textFieldSize
                    textField.setPrefWidth(textFieldSize);
                    textField.setPrefHeight(textFieldSize);

                    // Center text
                    textField.setAlignment(Pos.CENTER);

                    //use GridPane to place the textField node
                    GridPane.setConstraints(textField, inner, outer);
                    gridPane.getChildren().add(textField);
                }
            }

            // Configure row/column constraints if you want equal sizing
            for (int i = 0; i < rows + 2; i++) {
                gridPane.getRowConstraints().add(new RowConstraints(textFieldSize));
            }
            for (int i = 0; i < cols + 2; i++) {
                gridPane.getColumnConstraints().add(new ColumnConstraints(textFieldSize));
            }

            //clear and add Gridpane to the AnchorPane showAnchorPane
            showAnchorPane.getChildren().clear();
            showAnchorPane.getChildren().add(gridPane);

            //Once Grid created successfully show a success message through LeftStatusOutput
            leftStatusOutput.setTextFill(Color.GREEN);
            leftStatusOutput.setText("Grid created!");

        } catch (NumberFormatException e) {
            leftStatusOutput.setText("Rows and columns must be integers");
        }catch (Exception e){
            leftStatusOutput.setText("Error: " + e.getMessage());
        }
    }




}