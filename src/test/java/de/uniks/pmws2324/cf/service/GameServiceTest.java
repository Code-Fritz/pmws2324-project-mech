package de.uniks.pmws2324.cf.service;

import de.uniks.pmws2324.cf.model.Field;
import de.uniks.pmws2324.cf.model.Player;
import de.uniks.pmws2324.cf.util.Phase;
import org.junit.jupiter.api.Test;

import java.util.List;

import static de.uniks.pmws2324.cf.Constants.*;
import static org.junit.jupiter.api.Assertions.*;

public class GameServiceTest {
    @Test
    public void initGameTest()
    {
        //create Game
        GameService gameService = new GameService();
        gameService.initGame("Clemens", "Natascha");

        //Assert whether the gameboard was constructed correctly
        //does ConnectFour has a 1st field?
        assertNotNull(gameService.getConnectFour().getFirstField());
        //go through whole gameboard(snakelike): check if it is 7*6
        Field actF = gameService.getConnectFour().getFirstField();
        for (int r = 0; r < 3;r++)
        {
            for (int c=0; c < 6; c++)
            {
                assertNotNull(actF.getRight());
                actF = actF.getRight();
            }
            actF = actF.getBelow();
            for (int c=0; c < 6; c++)
            {
                assertNotNull(actF.getLeft());
                actF = actF.getLeft();
            }
            actF = actF.getBelow();
        }

        List <Player> player = gameService.getConnectFour().getPlayers();
        //check 1st Player
        assertNotNull(player.get(0));
        assertEquals("Clemens", player.get(0).getName());
        assertEquals(COLOR1STRING, player.get(0).getColour());
        assertEquals(21, player.get(0).getTokensLeft());
        //check 2nd Player
        assertNotNull(player.get(1));
        assertEquals("Natascha", player.get(1).getName());
        assertEquals(COLOR2STRING, player.get(1).getColour());
        assertEquals(21, player.get(1).getTokensLeft());

        //check whether there is an active player
        assertNotNull (gameService.getConnectFour().getActivePlayer());
    }

    @Test
    public void placeTokenTest()
    {
        //create Game
        GameService gameService = new GameService();
        gameService.initGame("Clemens", "Natascha");

        //saving LeftTokens from Player1
        int tL1 = gameService.getConnectFour().getPlayers().get(0).getTokensLeft();

        //fill 1st column with tokens
        for (int i=0; i<ROWS; i++)
        {
            //check whether the placement was successful and returned true
            assertTrue(gameService.placeToken(1));
            //checking whether leftTokens of the active player get reduced correctly
            tL1--;
            assertEquals(tL1, gameService.getConnectFour().getPlayers().get(0).getTokensLeft());
        }
        //try to add another token to 1st column and check, whether false is returned
        assertFalse(gameService.placeToken(1));
        //change activePlayer
        gameService.getConnectFour().setActivePlayer(gameService.getConnectFour().getPlayers().get(1));
        //place a token with other player
        assertTrue(gameService.placeToken(2));

        //check whether all tokens (with right owner) are on the right field
        Field actF = gameService.getConnectFour().getFirstField();
        for (int i=0; i<ROWS; i++)
        {
            assertNotNull(actF.getToken());
            assertEquals(gameService.getConnectFour().getPlayers().get(0), actF.getToken().getOwner());
            //next line helps, accessing 1 field of 2nd column easily by actF.getRight()
            if(i==ROWS-1){break;}
            actF = actF.getBelow();
        }
        actF= actF.getRight();
        assertEquals(gameService.getConnectFour().getPlayers().get(1), actF.getToken().getOwner());
    }

    @Test
    public void checkPhaseTest()
    {
        //create Game
        GameService gameService = new GameService();
        gameService.initGame("Clemens", "Natascha");

        //checking no tie/winning at the borders of gameboard
        gameService.placeToken(1);
        assertEquals(Phase.GAME, gameService.checkPhase());
        gameService.placeToken(4);
        assertEquals(Phase.GAME, gameService.checkPhase());
        gameService.placeToken(COLUMNS);
        assertEquals(Phase.GAME, gameService.checkPhase());
        gameService.placeToken(2);
        assertEquals(Phase.GAME, gameService.checkPhase());
        //checking with different player
        gameService.getConnectFour().setActivePlayer(gameService.getConnectFour().getPlayers().get(1));
        for (int i = 0; i<3; i++)
        {
            gameService.placeToken(5);
            assertEquals(Phase.GAME, gameService.checkPhase());
        }
        gameService.placeToken(5);
        assertEquals(Phase.WINNER2, gameService.checkPhase());
        //checking whether row of 4 with other color at the end gets detected correctly
        gameService.getConnectFour().setActivePlayer(gameService.getConnectFour().getPlayers().get(0));
        gameService.placeToken(3);
        assertEquals(Phase.WINNER1, gameService.checkPhase());

        //check diagonal1
        gameService.placeToken(5);
        gameService.placeToken(4);
        gameService.placeToken(4);
        gameService.placeToken(4);
        gameService.placeToken(3);
        gameService.placeToken(3);
        assertEquals(Phase.GAME, gameService.checkPhase());
        gameService.placeToken(2);
        assertEquals(Phase.WINNER1, gameService.checkPhase());

        //check diagonal2
        gameService.getConnectFour().setActivePlayer(gameService.getConnectFour().getPlayers().get(1));
        gameService.placeToken(7);
        gameService.placeToken(7);
        gameService.placeToken(6);
        gameService.placeToken(6);
        gameService.placeToken(6);
        assertEquals(Phase.GAME, gameService.checkPhase());
        gameService.placeToken(4);
        assertEquals(Phase.WINNER2, gameService.checkPhase());

        //check tie
        //create fresh Game & fill gameboard with tokens (except one field)
        gameService = new GameService();
        gameService.initGame("Clemens", "Natascha");
        for (int c = 1; c == COLUMNS; c++)
        {
            for (int i = 1; i == ROWS; i++)
            {
                if (c==COLUMNS && i==ROWS)
                {break;}
                gameService.placeToken(c);
            }
        }
        //set tokens left to simulate a 'normal' game with alternating active players
        gameService.getConnectFour().getPlayers().get(0).setTokensLeft(0);
        gameService.getConnectFour().getPlayers().get(1).setTokensLeft(1);
        //place last token with different player
        gameService.getConnectFour().setActivePlayer(gameService.getConnectFour().getPlayers().get(1));
        gameService.placeToken(7);
        //check for tie
        assertEquals(Phase.TIE, gameService.checkPhase());
    }

    //Test shall not test the functions of checkPhase() or placeToken()
    // !!! Therefore it tests the private Method alternateActPLayers() & the correct return of finishMove() !!!
    @Test
    public void FinishMoveTest()
    {
        //create Game
        GameService gameService = new GameService();
        gameService.initGame("Clemens", "Natascha");

        // creating little gamescenario
        // Testing for alternating actPlayers & the return GAME from finshMove()
        for (int i = 0; i<3; i++)
        {
            assertEquals(gameService.getConnectFour().getActivePlayer(), gameService.getConnectFour().getPlayers().get(0));
            gameService.placeToken(1);
            assertEquals(gameService.finishMove(), Phase.GAME);
            assertEquals(gameService.getConnectFour().getActivePlayer(), gameService.getConnectFour().getPlayers().get(1));
            gameService.placeToken(2);
            assertEquals(gameService.finishMove(), Phase.GAME);
        }
        //checking for return WINNER...
        assertEquals(gameService.getConnectFour().getActivePlayer(), gameService.getConnectFour().getPlayers().get(0));
        gameService.placeToken(1);
        assertEquals(gameService.finishMove(), Phase.WINNER1);
        assertEquals(gameService.getConnectFour().getActivePlayer(), gameService.getConnectFour().getPlayers().get(1));
        gameService.placeToken(2);
        assertEquals(gameService.finishMove(), Phase.WINNER2);
    }
}
