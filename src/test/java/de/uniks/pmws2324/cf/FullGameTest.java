package de.uniks.pmws2324.cf;

import de.uniks.pmws2324.cf.controller.IngameController;
import javafx.application.Platform;
import javafx.stage.Stage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;

import static org.testfx.api.FxAssert.verifyThat;
import static org.testfx.matcher.control.TextMatchers.hasText;


class FullGameTest extends ApplicationTest {
    private Stage stage;
    private App app;

    //makes sure the Game starts and opens
    @Override
    public void start(Stage stage) throws Exception {
        this.app = new App();
        this.stage = stage;
        app.start(stage);
    }

    @Test
    public void winNormalGameTest()
    {
        //check stageTitle
        Assertions.assertEquals(stage.getTitle(), "ConnectFour");
        //go through Setup:
        //type 2 Names into Textfields
        clickOn("#player1Textfield").write("Clemens");
        clickOn("#player2Textfield").write("Natascha");
        //click startGameButton
        clickOn("#startGameButton");

        //From now on in IngameScreen
        //check all labels for their initial values
        verifyThat("#turnInfoLabel", hasText("It's " + ((IngameController) app.getMyController()).getGameService().getConnectFour().getActivePlayer().getName() + "'s turn..."));
        verifyThat("#player1NameLabel", hasText("Player: " + ((IngameController) app.getMyController()).getGameService().getConnectFour().getPlayers().get(0).getName()));
        verifyThat("#player2NameLabel", hasText("Player: " + ((IngameController) app.getMyController()).getGameService().getConnectFour().getPlayers().get(1).getName()));
        verifyThat("#player1ColourLabel", hasText("Colour: " + Constants.COLOR1STRING));
        verifyThat("#player2ColourLabel", hasText("Colour: " + Constants.COLOR2STRING));
        verifyThat("#player1TokensLeftLabel", hasText( 21- ((IngameController) app.getMyController()).getGameService().getConnectFour().getPlayers().get(0).getPlacedTokens().size() + " Tokens left"));
        verifyThat("#player2TokensLeftLabel", hasText( 21- ((IngameController) app.getMyController()).getGameService().getConnectFour().getPlayers().get(1).getPlacedTokens().size() + " Tokens left"));

        //click on Canvas
        moveTo("#gameBoardCanvas");
        //place Tokens in two one-coloured columns
        // always check if the labels have the right texts
        for (int i=0; i<4; i++)
        {
            moveBy(50, 0);
            clickOn();
            if(i==3)
            {break;}
            verifyThat("#turnInfoLabel", hasText("It's " + ((IngameController) app.getMyController()).getGameService().getConnectFour().getActivePlayer().getName() + "'s turn..."));
            moveBy(-50,0);
            clickOn();
            verifyThat("#turnInfoLabel", hasText("It's " + ((IngameController) app.getMyController()).getGameService().getConnectFour().getActivePlayer().getName() + "'s turn..."));
            verifyThat("#player1TokensLeftLabel", hasText( 21- ((IngameController) app.getMyController()).getGameService().getConnectFour().getPlayers().get(0).getPlacedTokens().size() + " Tokens left"));
            verifyThat("#player2TokensLeftLabel", hasText( 21- ((IngameController) app.getMyController()).getGameService().getConnectFour().getPlayers().get(1).getPlacedTokens().size() + " Tokens left"));
        }
        //save playername of winning PLayer for later
        String winningPlayer = ((IngameController) app.getMyController()).getGameService().getConnectFour().getPlayers().get(0).getName();
        sleep(4000);
        //after GameOverScreen opened:
        // check that the right winner gets displayed
        verifyThat("#winnerInfoLabel", hasText(winningPlayer + " won the Game!!!"));
    }
}