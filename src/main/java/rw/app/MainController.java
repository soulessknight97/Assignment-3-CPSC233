package rw.app;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
import javafx.scene.paint.Color;
import javafx.scene.text.TextBoundsType;
import javafx.util.StringConverter;
import rw.battle.Battle;
import rw.battle.Maximal;
import rw.battle.PredaCon;
import rw.enums.WeaponType;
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

    @FXML
    private RadioButton predaConRadioButton;
    @FXML
    private RadioButton maximalRadioButton;

    @FXML
    private TextField PredaConSymbol;
    @FXML
    private TextField PredaConName;
    @FXML
    private TextField PredaConHealth;
    @FXML
    private ChoiceBox<WeaponType> predaConChoiceBox;

    @FXML
    private TextField maximalSymbol;
    @FXML
    private TextField maximalName;
    @FXML
    private TextField maximalHealth;
    @FXML
    private TextField maximalWeapon;
    @FXML
    private TextField maximalArmor;


    /**
     * Set up the window state
     */
    @FXML
    public void initialize() {
        // Initialize the ChoiceBox with the WeaponType enum values
        predaConChoiceBox.getItems().setAll(WeaponType.values());
        predaConChoiceBox.setConverter(new StringConverter<WeaponType>() {
            @Override
            public String toString(WeaponType weaponType) {
                return weaponType.name();
            }
            @Override
            public WeaponType fromString(String string) {
                return WeaponType.valueOf(string);
            }
        });
        predaConChoiceBox.getSelectionModel().selectFirst();

        // Ensure the radio buttons are in a ToggleGroup so only one can be selected at a time
        ToggleGroup toggleGroup = new ToggleGroup();
        predaConRadioButton.setToggleGroup(toggleGroup);
        maximalRadioButton.setToggleGroup(toggleGroup); // Make sure the ID here matches the FXML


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
        try {

            int rows = Integer.parseInt(rowTextField.getText());
            int cols = Integer.parseInt(columnTextField.getText());
            battle = new Battle(rows, cols); // Initialize the battle model

            // Initialize gridPane
            gridPane.getChildren().clear(); // Clear any existing content in the grid
            gridPane.getRowConstraints().clear(); // Clear any row constraints
            gridPane.getColumnConstraints().clear(); // Clear any column constraints

            double textFieldSize = 30.0;
            // Create the grid with TextFields and set the event handler
            for (int outer = 0; outer < rows + 2 ; outer++) {
                for (int inner = 0; inner < cols + 2; inner++) {
                    TextField textField = new TextField();
                    if(outer == 0 || inner == 0 || outer == rows + 1 || inner == cols + 1){
                        textField.setText("#");
                    }
                    else {
                        textField.setText(".");
                    }
                    textField.setPrefWidth(textFieldSize);
                    textField.setPrefHeight(textFieldSize);
                    textField.setAlignment(Pos.CENTER);
                    // Set the click handler for each TextField
                    //if(!textField.getText().equals("#")){
                        textField.setOnMouseClicked(this::clickGridCell);
                    //}
                    gridPane.add(textField, inner, outer); // Add TextField to the GridPane
                }
            }

            // Configure row/column constraints if you want equal sizing
            for (int i = 0; i < cols; i++) {
                gridPane.getColumnConstraints().add(new ColumnConstraints(textFieldSize));
            }
            for (int i = 0; i < rows; i++) {
                gridPane.getRowConstraints().add(new RowConstraints(textFieldSize));
            }

            // Add GridPane to the AnchorPane
            showAnchorPane.getChildren().clear();
            showAnchorPane.getChildren().add(gridPane);

            leftStatusOutput.setTextFill(Color.GREEN);
            leftStatusOutput.setText("Grid created successfully.");
        } catch (NumberFormatException e) {
            leftStatusOutput.setTextFill(Color.RED);
            leftStatusOutput.setText("Rows and columns must be integers.");
        }
    }

    @FXML
    private void clickGridCell(MouseEvent event) {

        TextField source= (TextField) event.getSource();
        int column = GridPane.getColumnIndex(source);
        int row = GridPane.getRowIndex(source);

        //adjust index for borders
        int adjustRow = row - 1;
        int adjustColumn = column - 1;


        //we adjust grid because we want to make sure when we click a certain textfield its within the Battle Grid
        //and it excludes the borders "#"
        if(adjustRow >= 0 && adjustRow < battle.getRows() && adjustColumn >=0 && adjustColumn < battle.getColumns()){// Check which RadioButton is selected and add the corresponding entity
            if (predaConRadioButton.isSelected()) {
                // Create a PredaCon and update the grid
                WeaponType weaponType = predaConChoiceBox.getSelectionModel().getSelectedItem();
                PredaCon predaCon = new PredaCon(PredaConSymbol.getText().charAt(0), PredaConName.getText(), Integer.parseInt(PredaConHealth.getText()), weaponType);
                battle.addEntity(adjustRow, adjustColumn, predaCon);
                source.setText(String.valueOf(PredaConSymbol.getText().charAt(0)));

            } else if (maximalRadioButton.isSelected()) { // Make sure the ID matches the FXML
                // Create a Maximal and update the grid
                Maximal maximal = new Maximal(maximalSymbol.getText().charAt(0), maximalName.getText(), Integer.parseInt(maximalHealth.getText()), Integer.parseInt(maximalWeapon.getText()), Integer.parseInt(maximalArmor.getText()));
                battle.addEntity(adjustRow, adjustColumn, maximal);
                source.setText(String.valueOf(maximalSymbol.getText().charAt(0)));
            }
        }
    }


}