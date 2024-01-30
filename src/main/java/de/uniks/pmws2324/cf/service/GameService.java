package de.uniks.pmws2324.cf.service;

import de.uniks.pmws2324.cf.model.*;
import de.uniks.pmws2324.cf.util.Phase;

import java.util.Objects;

import static de.uniks.pmws2324.cf.Constants.*;

public class GameService {
    private ConnectFour connectFour;

    //Getter
    public ConnectFour getConnectFour() {
        return connectFour;
    }


    public GameService initGame(String player1Name, String player2Name)
    {
        //generate game-board (Constants.ROWS*COLUMNS) out of new Fields with left, right, above, below references
        // Array is just existing in initGame()!
        Field [][] genFields =new Field[ROWS+1][COLUMNS+1];
        for (int row=1 ; row<ROWS+1; row++)
        {
            for (int column=1 ; column<COLUMNS+1; column++)
            {
                genFields[row][column] = new Field()
                        .setLeft(genFields[row][column-1])
                        .setAbove(genFields[row-1][column]);

            }
        }
// TODO wenn nicht besser funzt, damm musst halt das hier nehmen
//        Field [][] genFields =new Field[ROWS+1][COLUMNS+1];
//        for (int row=0 ; row<ROWS; row++)
//        {
//            for (int column=0 ; column<COLUMNS; column++)
//            {
//                genFields[row][column] = new Field();
//            }
//        }
//        for (int row=0 ; row<ROWS; row++)
//        {
//            for (int column=0 ; column<COLUMNS; column++)
//            {
//                genFields[row][column]
//                        .setRight(genFields[row][column+1])
//                        .setBelow(genFields[row+1][column]);
//            }
//        }

        //a new ConnectFour-Game, with its first field & players
        // 2 new Players with Colour and Tokennumber from Constants & passed name are added to the ConnectFours' players-list
        //Todo first player zu 0/0
        connectFour = new ConnectFour()
                .setFirstField(genFields[1][1])
                .withPlayers(new Player().setColour(COLOR1STRING).setTokensLeft(TOKENSPERPLAYER).setName(player1Name),
                        new Player().setColour(COLOR2STRING).setTokensLeft(TOKENSPERPLAYER).setName(player2Name));
        //activePLayer is set to the 1st one
        connectFour.setActivePlayer(connectFour.getPlayers().get(0));
        return this;
    }

    //returns the first Field of a passed column
    private Field get1stOfColumn (int column)
    {
        Field actF = connectFour.getFirstField();
        for (int i = 1; i < column; i++ )
        {
            actF = actF.getRight();
        }
        return actF;
    }

    //places a token of the active player at a passed column(int) of the gameboard
    // returns false, if column is already full
    // if everything worked, returns true
    public boolean placeToken (int column)
    {
        //saves 1st Field of the desired column
        Field actF = get1stOfColumn(column);
        //returns false, in case of full column
        if (Objects.nonNull(actF.getToken())) {return false;}
        else
        {
            //after while... actF has the first free field in the column
            while (Objects.nonNull(actF.getBelow()) && Objects.isNull(actF.getBelow().getToken()) )
            {
                actF = actF.getBelow();
            }
            //a Token of the active Player is placed at this field, his number of leftTokens is reduced by 1
            actF.setToken(new Token().setOwner(connectFour.getActivePlayer().setTokensLeft(connectFour.getActivePlayer().getTokensLeft()-1)));
            return true;
        }
    }

    //made for a game with 2 players!!
    //sets activePlayer to the currently inactive player
    private void alternateActPlayers()
    {
        Player player1 = connectFour.getPlayers().get(0);
        Player player2 = connectFour.getPlayers().get(1);
        if (player1 == connectFour.getActivePlayer()) {
            connectFour.setActivePlayer(player2);}
        else if (player2 == connectFour.getActivePlayer()) {
            connectFour.setActivePlayer(player1);}
    }

    public Phase finishMove()
    {
        //check for winner/tie/game
        Phase phase = checkPhase();
        //set the new activePlayer
        alternateActPlayers();
        return phase;
    }


    //Method returns Enum Phase: outgoing from the last placedToken(from active PLayer) it checks,
    // whether this token led to a player winning, a tie, or just normal game-phase
    // returns winner1 for players.get(0), winner2 for players.get(1)
    public Phase checkPhase()
    {
        //Save the last placed token
        Token currentToken = connectFour.getActivePlayer().getPlacedTokens().get(connectFour.getActivePlayer().getPlacedTokens().size()-1);
        //check vertically, step down (currentToken is the highest one in column)
        int vCounter = 1;
        Field actF = currentToken.getField();
        while (Objects.nonNull(actF.getBelow()) && Objects.nonNull(actF.getBelow().getToken()) && actF.getBelow().getToken().getOwner() == currentToken.getOwner())
        {
            vCounter++;
            actF = actF.getBelow();
        }
        //at this point vCounter saves the amount of vertical Tokens outgoing from currentToken, without changing owner

        //check horizontally
        int hCounter = 1;
        //reset actF
        actF = currentToken.getField();
        while (Objects.nonNull(actF.getLeft()) && Objects.nonNull(actF.getLeft().getToken()) && actF.getLeft().getToken().getOwner() == currentToken.getOwner())
        {
            hCounter++;
            actF = actF.getLeft();
        }
        //at this point hCounter saves amount of horizontal Tokens outgoing from currentToken to the left, without changing owner
        actF = currentToken.getField();
        while (Objects.nonNull(actF.getRight()) && Objects.nonNull(actF.getRight().getToken()) && actF.getRight().getToken().getOwner() == currentToken.getOwner())
        {
            hCounter++;
            actF = actF.getRight();
        }
        //at this point hCounter saves amount of horizontal Tokens outgoing from currentToken in both directions, without changing owner

        //check diagonally, starting left/bottom
        int d1Counter = 1;
        //reset actF
        actF = currentToken.getField();
        while (Objects.nonNull(actF.getLeft()) && Objects.nonNull(actF.getLeft().getBelow()) && Objects.nonNull(actF.getLeft().getBelow().getToken()) && actF.getLeft().getBelow().getToken().getOwner() == currentToken.getOwner())
        {
            d1Counter++;
            actF = actF.getLeft().getBelow();
        }
        //at this point d1Counter saves amount of diagonal Tokens from same owner outgoing from currentToken to the left/bottom
        actF = currentToken.getField();
        while (Objects.nonNull(actF.getRight()) && Objects.nonNull(actF.getRight().getAbove()) && Objects.nonNull(actF.getRight().getAbove().getToken()) && actF.getRight().getAbove().getToken().getOwner() == currentToken.getOwner())
        {
            d1Counter++;
            actF = actF.getRight().getAbove();
        }
        //at this point d1Counter saves amount of diagonal Tokens from same owner outgoing from currentToken from left/bottom to right/top

        //check diagonally, starting right/bottom
        int d2Counter = 1;
        //reset actF
        actF = currentToken.getField();
        while (Objects.nonNull(actF.getRight()) && Objects.nonNull(actF.getRight().getBelow()) && Objects.nonNull(actF.getRight().getBelow().getToken()) && actF.getRight().getBelow().getToken().getOwner() == currentToken.getOwner())
        {
            d2Counter++;
            actF = actF.getRight().getBelow();
        }
        //at this point d2Counter saves amount of diagonal Tokens from same owner outgoing from currentToken to the right/bottom
        actF = currentToken.getField();
        while (Objects.nonNull(actF.getLeft()) && Objects.nonNull(actF.getLeft().getAbove()) && Objects.nonNull(actF.getLeft().getAbove().getToken()) && actF.getLeft().getAbove().getToken().getOwner() == currentToken.getOwner())
        {
            d2Counter++;
            actF = actF.getLeft().getAbove();
        }
        //at this point d2Counter saves amount of diagonal Tokens from same owner outgoing from currentToken from left/top to right/bottom

        if (vCounter >= 4 || hCounter >= 4 || d1Counter >= 4 || d2Counter >= 4 )
        {
            if (currentToken.getOwner()==connectFour.getPlayers().get(0))
            {return Phase.WINNER1;}
            else if (currentToken.getOwner()==connectFour.getPlayers().get(1))
            {return Phase.WINNER2;}
        }
        //when all 21 Tokens each are placed, there is a tie
        else if (connectFour.getPlayers().get(0).getTokensLeft() + connectFour.getPlayers().get(1).getTokensLeft() == 0)
            {return Phase.TIE;}

        return Phase.GAME;
    }
}
