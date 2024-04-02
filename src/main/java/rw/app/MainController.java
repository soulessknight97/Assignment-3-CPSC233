package rw.app;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
import javafx.scene.paint.Color;
import javafx.scene.text.TextBoundsType;
import javafx.util.StringConverter;
import rw.battle.*;
import rw.enums.WeaponType;
import rw.util.Reader;
import rw.util.Writer;

import java.io.File;

public class MainController {

    //Store the data of editor
    private Battle battle;
    private File loadedFile;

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

    @FXML
    private RadioButton deleteEntity;

    @FXML
    private TextArea detailsTextArea;





    /**
     * Set up the window state
     */
    @FXML
    public void initialize() {
        // Initialize the ChoiceBox with the WeaponType enum values
        predaConChoiceBox.getItems().setAll(WeaponType.values());

        //Here I am setting a custom StringCoverter for the choiceBox for the WeaponType for predaCon
        predaConChoiceBox.setConverter(new StringConverter<WeaponType>() {

            //this method converts the ENUM type to a String (e.g. weaponType.Claws -> "Claws")
            @Override
            public String toString(WeaponType weaponType) {
                return weaponType.name() + "(" + weaponType.getWeaponStrength() + ")";
            }

            //This method to convert the string back to an ENUM value
            @Override
            public WeaponType fromString(String string) {
                return WeaponType.valueOf(string);
            }
        });
        //This shows the starting choice for the choiceBox when the program is launched
        predaConChoiceBox.getSelectionModel().selectFirst();

        // Ensure the radio buttons are in a ToggleGroup so only one can be selected at a time
        ToggleGroup toggleGroup = new ToggleGroup();
        predaConRadioButton.setToggleGroup(toggleGroup);
        maximalRadioButton.setToggleGroup(toggleGroup);
        deleteEntity.setToggleGroup(toggleGroup);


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
                loadBattleInGUI();
                loadedFile = file;
            } catch (Exception e) {

                throw new RuntimeException("Error while loading file", e);
            }
        }

    }

    /**
     * This function is very similar to create new Battle but it uses the load button to load a battle from
     * a text file
     * */
    private void loadBattleInGUI() {

        try {
            gridPane.getChildren().clear(); // Clear any existing content in the grid
            gridPane.getRowConstraints().clear(); // Clear any row constraints
            gridPane.getColumnConstraints().clear(); // Clear any column constraints
            //set the textField Size
            double textFieldSize = 30.0;

            int row = battle.getRows();
            int col = battle.getColumns();

            for(int outter = 0 ; outter < row + 2 ; outter++){
                for (int inner = 0; inner < col + 2; inner++){
                    TextField textField = new TextField();

                    if(outter == 0 || inner == 0 || outter == row + 1 || inner == col + 1){
                        textField.setText("#");
                    }
                    else{
                        int adjustedRow = outter - 1;
                        int adjustedCol = inner - 1;
                        Entity entity = battle.getEntity(adjustedRow, adjustedCol);
                        if(entity instanceof Wall){
                            textField.setText(String.valueOf(entity.getSymbol()));
                        }
                        else if (entity instanceof PredaCon) {
                            textField.setText(String.valueOf((char)entity.getSymbol()));
                        }
                        else if (entity instanceof Maximal){
                            textField.setText(String.valueOf((char)entity.getSymbol()));
                        }
                        else {
                            textField.setText(".");
                        }
                    }
                    //setting the width and height
                    textField.setPrefWidth(textFieldSize);
                    textField.setPrefHeight(textFieldSize);

                    //setting position alignment
                    textField.setAlignment(Pos.CENTER);


                    //setting an event handler for the mouse click because I need this to be dynamically handle this
                    //during runtime each text field has been set the event handler except the "#".
                    //Please see clickGridCell for more details
                    textField.setOnMouseClicked(this::clickGridCell);
                    textField.setOnMouseEntered(this::showDetails);

                    // Add TextField to the GridPane
                    gridPane.add(textField, inner, outter);

                }
            }
            // Configure row/column constraints if you want equal sizing
            for (int i = 0; i < col + 2; i++) {
                gridPane.getColumnConstraints().add(new ColumnConstraints(textFieldSize));
            }
            for (int i = 0; i < row + 2; i++) {
                gridPane.getRowConstraints().add(new RowConstraints(textFieldSize));
            }

            // Add GridPane to the AnchorPane
            showAnchorPane.getChildren().clear();
            showAnchorPane.getChildren().add(gridPane);

            // Added some additional error handling for leftStatusOutput
            leftStatusOutput.setTextFill(Color.GREEN);
            leftStatusOutput.setText("Grid created successfully.");

            //assigned right status output once new battle is created or loaded
            rightStatusOutput.setTextFill(Color.BLACK);
            rightStatusOutput.setText("Battle is currently ON");
        } catch (Exception e) {
            leftStatusOutput.setTextFill(Color.RED);
            leftStatusOutput.setText("There is an exception cannot load file " + e.getMessage());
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

    @FXML
    public void saveToExistingFile(){

        if(loadedFile != null){
            try {
                //calling saveBattle in Writer class
                Writer.saveBattle(battle,loadedFile);
                leftStatusOutput.setTextFill(Color.GREEN);
                leftStatusOutput.setText("Saved progress to existing file.");
            } catch (Exception e) {
                leftStatusOutput.setTextFill(Color.RED);
                leftStatusOutput.setText("Error saving to existing file, Please use 'Save As' option to save to a new text file");
            }

        } else {
            SaveFile();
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
        alert.setContentText(" Author: Jonathan Hudson \n Student: Hamza Ata \n Email: hamza.ata@ucalgary.ca \n Tutorial 14 \n Version: v1.0 \n This is a Battle editor for PredaCons versus Maximals");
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


            //initializing variable for rows and columns and getting text from the textFields
            int rows = Integer.parseInt(rowTextField.getText());
            int cols = Integer.parseInt(columnTextField.getText());
            //creating a Battle with the rows and columns in the textfield
            battle = new Battle(rows, cols);

            // Initialize gridPane
            gridPane.getChildren().clear(); // Clear any existing content in the grid
            gridPane.getRowConstraints().clear(); // Clear any row constraints
            gridPane.getColumnConstraints().clear(); // Clear any column constraints

            //set the textField Size
            double textFieldSize = 30.0;

            // Create the grid with TextFields and set the event handler
            for (int outer = 0; outer < rows + 2 ; outer++) {
                for (int inner = 0; inner < cols + 2; inner++) {
                    //using a nested loop and creating a textField to hold the ". or "#"
                    TextField textField = new TextField();
                    if(outer == 0 || inner == 0 || outer == rows + 1 || inner == cols + 1){
                        textField.setText("#");
                    }
                    else {
                        textField.setText(".");
                    }
                    //setting the width and height
                    textField.setPrefWidth(textFieldSize);
                    textField.setPrefHeight(textFieldSize);

                    //setting position alignment
                    textField.setAlignment(Pos.CENTER);


                    //setting an event handler for the mouse click because I need this to be dynamically handle this
                    //during runtime each text field has been set the event handler except the "#".
                    //Please see clickGridCell for more details
                    textField.setOnMouseClicked(this::clickGridCell);
//                    this event handler is so that when the deleteEntity radio button is selected I want to be able to
//                    right-click and delete the entity off the grid as well. There's no really use of it but since Johnathan
//                    used it in the video i though i could implement it as well
//                     textField.setOnMouseClicked(this::deleteUsingRightClick);
                    //this event handler is also super important as when i hover over a particular text box
                    //this takes care of viewing the details in the details textArea
                    textField.setOnMouseEntered(this::showDetails);


                    // Add TextField to the GridPane
                    gridPane.add(textField, inner, outer);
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

            // Added some additional error handling for legtStatusOutput
            leftStatusOutput.setTextFill(Color.GREEN);
            leftStatusOutput.setText("Grid created successfully.");

            rightStatusOutput.setTextFill(Color.BLACK);
            rightStatusOutput.setText("Battle is currently ON");

        } catch (NumberFormatException e) {
            leftStatusOutput.setTextFill(Color.RED);
            leftStatusOutput.setText("Rows and columns must be integers.");
        }
    }

//    private void deleteUsingRightClick(MouseEvent event) {
//
//       if (event.getButton() == MouseButton.SECONDARY){
//            TextField source = (TextField) event.getSource();
//            int column = GridPane.getColumnIndex(source);
//            int row = GridPane.getRowIndex(source);
//
//            //adjust indexes for borders
//            int adjustRow = row - 1;
//            int adjustColumn = column - 1;
//
//
//            //we adjust grid because we want to make sure when we click a certain textfield its within the Battle Grid,
//            //and it excludes the borders "#"
//            if (adjustRow >= 0 && adjustRow < battle.getRows() && adjustColumn >= 0 && adjustColumn < battle.getColumns()) {
//
//                    // Set the TextField back to "."
//                    source.setText(".");
//                    // Call the deleteEntity function in the Battle class
//                    battle.deleteEntity(adjustRow, adjustColumn);
//
//                    // Display a success message on the left status output
//                    leftStatusOutput.setTextFill(Color.GREEN);
//                    leftStatusOutput.setText("Deleted entity successfully.");
//
//            }
//        }
//    }

    /**
     * This function is a function that is called as an event handler in createNewBattle
     * The Purpose of this is when I hover over a certain textField in the grid with an entity
     * this will display the information about that entity in the textArea under details section
     * */
    private void showDetails(MouseEvent event) {

        //initializing textfield, row and column
        TextField source = (TextField) event.getSource();
        int column = GridPane.getColumnIndex(source);
        int row = GridPane.getRowIndex(source);

        //adjust indexes for borders
        int adjustRow = row - 1;
        int adjustColumn = column - 1;

        //incase you are hovering over border which is not a wall entity
        if(source.getText().equals("#")){
            detailsTextArea.setText("This is a WALL\nSymbol '#'");
        }
        else if(adjustRow >= 0 && adjustRow < battle.getRows() && adjustColumn >=0 && adjustColumn < battle.getColumns()){
            //initiating an entity
            Entity entity = battle.getEntity(adjustRow, adjustColumn);

            //if entity is not null
            if(entity != null){

                //checking whether its a wall entity
                if(entity instanceof Wall){
                    detailsTextArea.setText("This is a Wall \n Symbol: " + entity.getSymbol());
                }
                else if (entity instanceof PredaCon)
                {
                    //checking whether its a PredaCon entity and entering details I tried using the toString Method here
                    //but there were no "\n" so implemented the thing myself
                    detailsTextArea.setText("PredaCon Name: " + ((PredaCon) entity).getName() + "\n" +
                            "Symbol: " + entity.getSymbol() + "\n" +
                            "Health: " + ((PredaCon) entity).getHealth() + "\n" +
                            "Weapon Type: " + ((PredaCon) entity).getWeaponType()+ "\n" +
                            "Weapon Strength: " + ((PredaCon) entity).weaponStrength());
                }
                else if (entity instanceof Maximal){
                    //checking whether its a Maximal entity and entering details I tried using the toString Method here
                    //but there were no "\n" so implemented the thing myself
                    detailsTextArea.setText( "Maximal Name: " + ((Maximal) entity).getName() + "\n" +
                            "Symbol: " + entity.getSymbol() + "\n" +
                            "Health: " + ((Maximal) entity).getHealth() + "\n" +
                            "Weapon Strength: " + ((Maximal) entity).weaponStrength() + "\n" +
                            "Armor: " + ((Maximal)entity).armorStrength());

                }
            }
            else {

                detailsTextArea.setText("This field has no entity currently \nnull");
            }

        }else {
            //outside of the Grid
            detailsTextArea.setText("This is outside of battle grid");
        }


    }


    /**
     * This Function is an event handler and is called in the createNewBattle function
     * the purpose of this function is to enable the textfields that are generated when we click create new battle
     * to be able to add a PredaCon or Maximal using the mouse click dynamically
     * */
    @FXML
    private void clickGridCell(MouseEvent event) {

        //initializing textfield, row and column
        TextField source = (TextField) event.getSource();
        int column = GridPane.getColumnIndex(source);
        int row = GridPane.getRowIndex(source);

        //adjust indexes for borders
        int adjustRow = row - 1;
        int adjustColumn = column - 1;


        //we adjust grid because we want to make sure when we click a certain textfield its within the Battle Grid,
        //and it excludes the borders "#"
        if(adjustRow >= 0 && adjustRow < battle.getRows() && adjustColumn >=0 && adjustColumn < battle.getColumns()){
            try {
                //checking if delete Entity radioButton is selected
                if(deleteEntity.isSelected()){

                    //set the textField back to "."
                    source.setText(".");
                    //calling the deleteEntity function in Battle class
                    battle.deleteEntity(adjustRow, adjustColumn);

                    //success message on the left
                    leftStatusOutput.setTextFill(Color.GREEN);
                    leftStatusOutput.setText("Deleted Entity Successfully.");
                }
                else{

                    // Check which RadioButton is selected and add the corresponding entity from predaCon or maximal
                    if (predaConRadioButton.isSelected()) {
                        // Create a PredaCon and update the grid
                        WeaponType weaponType = predaConChoiceBox.getSelectionModel().getSelectedItem();
                        PredaCon predaCon = new PredaCon(PredaConSymbol.getText().charAt(0), PredaConName.getText(), Integer.parseInt(PredaConHealth.getText()), weaponType);
                        battle.addEntity(adjustRow, adjustColumn, predaCon);
                        source.setText(String.valueOf(PredaConSymbol.getText().charAt(0)));
                        //success message on the left
                        leftStatusOutput.setTextFill(Color.GREEN);
                        leftStatusOutput.setText("Added a new PredaCon");

                    } else if (maximalRadioButton.isSelected()) {

                        // Create a Maximal and update the grid
                        Maximal maximal = new Maximal(maximalSymbol.getText().charAt(0), maximalName.getText(), Integer.parseInt(maximalHealth.getText()), Integer.parseInt(maximalWeapon.getText()), Integer.parseInt(maximalArmor.getText()));
                        battle.addEntity(adjustRow, adjustColumn, maximal);
                        source.setText(String.valueOf(maximalSymbol.getText().charAt(0)));
                        //success message on the left
                        leftStatusOutput.setTextFill(Color.GREEN);
                        leftStatusOutput.setText("Added a new Maximal");
                    }
                }
            } catch (NumberFormatException e) {
                leftStatusOutput.setTextFill(Color.RED);
                leftStatusOutput.setText("Invalid data for one or more entries");

            }catch (Exception e){
                leftStatusOutput.setTextFill(Color.RED);
                leftStatusOutput.setText("Invalid data for one or more entries");
            }
        }
    }




}