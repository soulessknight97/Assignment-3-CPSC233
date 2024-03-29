package rw.util;

import rw.battle.Battle;
import rw.battle.Maximal;
import rw.battle.PredaCon;
import rw.battle.Wall;
import rw.enums.WeaponType;

import java.io.*;

/**
 * Class to assist reading in battle file
 *
 * @author Jonathan Hudson
 * @version 1.0
 */
public final class Reader {

    public static Battle loadBattle(File file) {

        int rows = 0;
        int colums = 0;
        Battle battle;
        String line;
        String[] split;

        //entity characteristics
        char symbol;
        String name;
        int healthAmount;
        int attackStrength;
        int armorStrength;



        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));

            while ((line = bufferedReader.readLine()) != null){
                if(line.trim().isEmpty() == false){
                    try {
                        rows = Integer.parseInt(line);
                    } catch (NumberFormatException e) {
                        throw new RuntimeException("The row integer could not be parsed");
                    }
                    break;
                }
            }
            while (( line = bufferedReader.readLine()) != null){
                if (line.trim().isEmpty() == false) {
                    try {
                        colums = Integer.parseInt(line);
                    } catch (NumberFormatException e) {
                        throw new RuntimeException("The column integer could not be parsed");
                    }
                    break;
                }
            }
            battle = new Battle(rows, colums);
            while ((line = bufferedReader.readLine()) != null){

                if (line.trim().isEmpty()) {
                    continue;
                }

                split = line.split(",");
                int row1 = Integer.parseInt(split[0]);
                int column1 = Integer.parseInt(split[1]);
                if(split.length == 2){
                    //do nothing because the grid will be null
                }
                else if(split.length == 3 && split[2].equals("WALL"))
                {
                    battle.addEntity(row1,column1, Wall.getWall());
                }
                else if(split.length == 7 && split[2].equals("PREDACON")){
                    symbol = split[3].charAt(0);
                    name = split[4];
                    healthAmount = Integer.parseInt(split[5]);
                    WeaponType weaponType = WeaponType.getWeaponType(split[6].charAt(0));
                    PredaCon predaCon  = new PredaCon(symbol,name,healthAmount,weaponType);
                    battle.addEntity(row1,column1, predaCon);

                }
                else if(split.length == 8 && split[2].equals("MAXIMAL")){
                    symbol = split[3].charAt(0);
                    name = split[4];
                    healthAmount = Integer.parseInt(split[5]);
                    attackStrength = Integer.parseInt(split[6]);
                    armorStrength = Integer.parseInt(split[7]);
                    Maximal maximal = new Maximal(symbol,name,healthAmount, attackStrength,armorStrength);
                    battle.addEntity(row1,column1, maximal);

                }

            }

            return battle;



        } catch (FileNotFoundException e) {
            throw new RuntimeException("File not found: " + file, e);
        } catch (IOException e) {
            throw new RuntimeException("Error reading file: " + file, e);
        }


    }
}
