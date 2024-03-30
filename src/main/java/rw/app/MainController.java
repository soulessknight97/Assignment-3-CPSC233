package rw.app;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import rw.battle.Battle;
import rw.util.Reader;
import rw.util.Writer;

import java.io.File;

public class MainController {

    //Store the data of editor
    private Battle battle;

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

    @FXML
    public void QuitButton(){
        Platform.exit();
    }

    @FXML
    public void aboutButton(){

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("About");
        alert.setHeaderText("Message");
        alert.setContentText(" Author: Jonathan Hudson \n Student: Hamza Ata \n Email: hamza.ata@ucalgary.ca \n Version: v1.0 \n This is a Battle editor for PredaCons versus Maximals");
        alert.showAndWait();

    }

}