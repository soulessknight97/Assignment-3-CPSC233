package rw.util;

import javafx.stage.FileChooser;
import rw.battle.*;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Writer {

    /**
     * this function will save my current progress of the simulation to a text file
     * */
    public static void saveBattle(Battle battle, File file){

        //initiating an entity object
        Entity entity;

        try {
            //initiating a fileWriter object and passing the parameter File to its constructor
            FileWriter fileWriter = new FileWriter(file);
            //writing rows and columns to the first 2 lines
            fileWriter.write(battle.getRows() + "\n");
            fileWriter.write(battle.getColumns() + "\n");

            for(int outter = 0 ; outter < battle.getRows() ; outter++){
                for (int inner = 0 ; inner < battle.getColumns() ; inner++){
                    //using a nested loop
                    //to get entity at a certain location on the grid
                    entity = battle.getEntity(outter, inner);
                    //if null then continue
                    if(entity == null){
                        continue;
                    }
                    else if(entity instanceof Wall){
                        //if instance of Wall then print row, column, Wall
                        fileWriter.write(outter + "," + inner + ",WALL" + "\n");
                    }
                    else if(entity instanceof PredaCon){
                        //if predaCon print predaCon details
                        PredaCon predaCon = (PredaCon) entity;
                        fileWriter.write(outter + "," + inner + "," + "PREDACON" + "," + predaCon.getSymbol() + "," + predaCon.getName() + "," + predaCon.getHealth() + "," + predaCon.getWeaponType().name().charAt(0) + "\n" );

                    }
                    else if(entity instanceof Maximal){

                        //if Maximal print maximal details
                        Maximal maximal = (Maximal) entity;
                        fileWriter.write(outter + "," + inner + "," + "MAXIMAL" + "," + maximal.getSymbol() + "," + maximal.getName() + "," + maximal.getHealth() + "," + maximal.weaponStrength() + "," + maximal.armorStrength() + "\n");
                    }
                }
            }

            fileWriter.close();

        } catch (IOException e) {
            throw new RuntimeException("There was an error saving file " + e);
        }


    }

    /**
     * this function allows me to choose a saved file using a dialogue box
     * */
    public static File chooseSavedFile(){

        //initiated a file chooser object
        FileChooser fileChooser = new FileChooser();
        //set the title for the window
        fileChooser.setTitle("Save file");
        //can only select files ending in .txt
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));
        //return a file selected through openDialogue, if no file selected return null
        return fileChooser.showSaveDialog(null);
    }
}
