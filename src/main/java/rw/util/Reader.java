package rw.util;

import javafx.stage.FileChooser;
import rw.battle.Battle;
import rw.battle.Maximal;
import rw.battle.PredaCon;
import rw.battle.Wall;
import rw.enums.WeaponType;

import java.io.*;

/**
 * Class to assist reading in battle file
 * @param - File
 * @returns - Battle
 *
 * @author Jonathan Hudson
 * @version 1.0
 */
public final class Reader {

    public static Battle loadBattle(File file) {

        //initiating variables
        int rows = 0;
        int colums = 0;
        Battle battle;
        String line;
        String[] split;

        //initiating entity characteristics
        char symbol;
        String name;
        int healthAmount;
        int attackStrength;
        int armorStrength;



        try {
            //intiating a buffered reader and passed a fileReader in the constructor with file in the second constructor
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));

            //error checking for an empty line
            while ((line = bufferedReader.readLine()) != null){
                if(line.trim().isEmpty() == false){
                    try {
                        //getting the rows from the txt file
                        rows = Integer.parseInt(line);
                    } catch (NumberFormatException e) {
                        throw new RuntimeException("The row integer could not be parsed");
                    }
                    break;
                }
            }
            //error checking for empty line again
            while (( line = bufferedReader.readLine()) != null){
                if (line.trim().isEmpty() == false) {
                    try {
                        //getting columns from the txt file
                        colums = Integer.parseInt(line);
                    } catch (NumberFormatException e) {
                        throw new RuntimeException("The column integer could not be parsed");
                    }
                    break;
                }
            }
            //creating a new Battle object with rows and columns
            battle = new Battle(rows, colums);

            //now reading for entities
            while ((line = bufferedReader.readLine()) != null){

                //checking empty line
                if (line.trim().isEmpty()) {
                    continue;
                }

                //split the line in an array
                split = line.split(",");
                //first 2 indexes are rows and columns
                int row1 = 0;
                try {
                    row1 = Integer.parseInt(split[0]);
                } catch (NumberFormatException e) {
                    throw new RuntimeException(e);
                }
                int column1 = 0;
                try {
                    column1 = Integer.parseInt(split[1]);
                } catch (NumberFormatException e) {
                    throw new RuntimeException(e);
                }
                //incase its just a row and a column
                if(split.length == 2){
                    //do nothing because the grid will be null
                }
                else if(split.length == 3 && split[2].equals("WALL"))
                {
                    //if there is a wall too
                    battle.addEntity(row1,column1, Wall.getWall());
                }
                else if(split.length == 7 && split[2].equals("PREDACON")){

                    //if the entity is a predacon
                    try {
                        symbol = split[3].charAt(0);
                        name = split[4];
                        healthAmount = Integer.parseInt(split[5]);
                        WeaponType weaponType = WeaponType.getWeaponType(split[6].charAt(0));
                        PredaCon predaCon  = new PredaCon(symbol,name,healthAmount,weaponType);
                        battle.addEntity(row1,column1, predaCon);
                    } catch (Exception e) {
                        throw new RuntimeException(e.getMessage());
                    }

                }
                else if(split.length == 8 && split[2].equals("MAXIMAL")){
                    //if the entity is a Maximal
                    try {
                        symbol = split[3].charAt(0);
                        name = split[4];
                        healthAmount = Integer.parseInt(split[5]);
                        attackStrength = Integer.parseInt(split[6]);
                        armorStrength = Integer.parseInt(split[7]);
                        Maximal maximal = new Maximal(symbol,name,healthAmount, attackStrength,armorStrength);
                        battle.addEntity(row1,column1, maximal);
                    } catch (Exception e) {
                        throw new RuntimeException(e.getMessage());
                    }

                }

            }

            //return the Battle
            return battle;



        } catch (FileNotFoundException e) {
            throw new RuntimeException("File not found: " + file, e);
        } catch (IOException e) {
            throw new RuntimeException("Error reading file: " + file, e);
        }


    }
    /**
     * this function uses a FileChooser to return a file to a function in Main Controller
     * @return File object
     */

    public static File chooseFile(){

        //initiated a file chooser object
        FileChooser fileChooser = new FileChooser();
        //set the title for the window
        fileChooser.setTitle("Load file");
        //can only select files ending in .txt
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));
        //return a file selected through openDialogue, if no file selected return null
        return fileChooser.showOpenDialog(null);

    }

}
