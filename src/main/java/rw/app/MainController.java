package rw.app;

import javafx.fxml.FXML;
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

}