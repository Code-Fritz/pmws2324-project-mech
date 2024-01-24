package de.uniks.pmws2324.cf.service;

import de.uniks.pmws2324.cf.model.ConnectFour;
import de.uniks.pmws2324.cf.model.Field;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

public class GameService {
    private ConnectFour connectFour;

    public void initGame()
    {
        List<Field> row0 = new ArrayList<>();
        List<Field> row1 = new ArrayList<>();
        List<Field> row2 = new ArrayList<>();
        List<Field> row3 = new ArrayList<>();
        List<Field> row4 = new ArrayList<>();
        List<Field> row5 = new ArrayList<>();
        List<Field> lastFields = new ArrayList<>();


        for (int i=0 ; i<7; i++)
        {
            Field newField0 = new Field().setLeft(lastFields.get(0));
            lastFields.add(newField0);
            row0.add(newField0);
            row1.add(new Field().setLeft(lastFields.get(1)));
            row0.add(lastField = new Field().setLeft(lastField));

        }

        List<Field> row2 = new ArrayList<>();
        row1.add(connectFour.getFirstField());
        for (int i=0 ; i<7; i++)
        {
            row2.add(lastField = new Field().setLeft(lastField));
        }

        Field [][] genFields =new Field[6][7];
        for (int row=0 ; row<6; row++)
        {
            for (int column=0 ; column<7; column++)
            {
                genFields[row][column] = new Field();
            }
        }
        for (int row=0 ; row<6; row++)
        {
            for (int column=0 ; column<7; column++)
            {

            }
        }

        //Todo das hinterher mit der letzten übriggebliebenen machen (Last fieldsliste)
        // connectFour = new ConnectFour().setFirstField(new Field());
    }
}
