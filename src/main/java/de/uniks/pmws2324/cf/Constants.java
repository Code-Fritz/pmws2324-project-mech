package de.uniks.pmws2324.cf;

import javafx.scene.paint.Color;


//central place für all constants
public class Constants {
    //TODO make it color
    public static final String COLOR1STRING = "RED";
    public static final String COLOR2STRING = "YELLOW";
    public static final String STANDARDNAME1 = "Player One";
    public static final String STANDARDNAME2 = "Player Two";
    public static final Color COLOREMPTY = Color.rgb(227,227,227);
    public static final Color STANDARDCOLOR1 = Color.DARKRED;
    public static final Color STANDARDCOLOR2 = Color.YELLOW;
    public static final Color MEMORYMODECOLOR = Color.DARKGRAY;
    public static final int ROWS = 6;
    public static final int COLUMNS = 7;
    public static final int TOKENSPERPLAYER = ROWS*COLUMNS/2;
    public static final int DELAYGAMEOVER = 2500;


    //Constants for drawing on Canvas
    public static final int TOKENSPACE = 10;
}
