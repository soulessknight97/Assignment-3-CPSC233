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

        Entity entity;

        try {
            FileWriter fileWriter = new FileWriter(file);
            fileWriter.write(battle.getRows() + "\n");
            fileWriter.write(battle.getColumns() + "\n");

            for(int outter = 0 ; outter < battle.getRows() ; outter++){
                for (int inner = 0 ; inner < battle.getColumns() ; inner++){
                    entity = battle.getEntity(outter, inner);
                    if(entity == null){
                        continue;
                    }
                    else if(entity instanceof Wall){
                        fileWriter.write(outter + "," + inner + ",WALL" + "\n");
                    }
                    else if(entity instanceof PredaCon){
                        PredaCon predaCon = (PredaCon) entity;
                        fileWriter.write(outter + "," + inner + "," + "PREDACON" + "," + predaCon.getSymbol() + "," + predaCon.getName() + "," + predaCon.getHealth() + "," + predaCon.getWeaponType().name().charAt(0) + "\n" );

                    }
                    else if(entity instanceof Maximal){
                        Maximal maximal = (Maximal) entity;
                        fileWriter.write(outter + "," + inner + "," + "MAXIMAL" + "," + maximal.getSymbol() + "," + maximal.getName() + "," + maximal.getHealth() + "," + maximal.weaponStrength() + "," + maximal.armorStrength() + "\n");
                    }
                }
            }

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
        return fileChooser.showOpenDialog(null);
    }
}
