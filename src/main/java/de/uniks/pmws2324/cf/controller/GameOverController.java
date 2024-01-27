package de.uniks.pmws2324.cf.controller;

import de.uniks.pmws2324.cf.App;
import de.uniks.pmws2324.cf.Main;
import de.uniks.pmws2324.cf.model.Player;
import de.uniks.pmws2324.cf.util.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.effect.BlurType;
import javafx.scene.effect.DropShadow;
import javafx.scene.text.Text;

import java.io.IOException;

import static de.uniks.pmws2324.cf.Constants.COLOR1;
import static de.uniks.pmws2324.cf.Constants.COLOR2;

public class GameOverController extends Controller{

    @FXML
    Text playAgainEmotionLabel;
    @FXML
    Text winnerInfoLabel;
    @FXML
    Button playAgainButton;
    @FXML
    Button toSetupScreenButton;
    private Phase phase;
    private Player player1;
    private Player player2;

    public GameOverController(App app, Phase phase, Player player1, Player player2) {
        super(app);
        this.phase = phase;
        this.player1 = player1;
        this.player2 = player2;
    }

    @Override
    public void init() {
        //FXML-file of GameOver-Screen is loaded and saved in parent
        final FXMLLoader loader = new FXMLLoader(Main.class.getResource("view/GameOver.fxml"));
        loader.setControllerFactory(c -> this);
        try {
            this.parent = loader.load();
        } catch (IOException e) {
            System.err.println("GameOver-FXML could not get loaded...");
            throw new RuntimeException(e);
        }
    }

    @Override
    public Parent render()
    {
        DropShadow shadow = new  DropShadow();
        shadow.setHeight(20);
        shadow.setOffsetY(3);
        shadow.setSpread(0.4);
        //setting initialValue for the WinnerInfo and playAgain-Button depending on the phase
        switch (phase)
        {
            case GAME:
                winnerInfoLabel.setText("Something went wrong...");
                System.out.println("Something went wrong. Game loaded GameOverScreen, although the actual Phase is Game...");
                break;
            case WINNER1:
                shadow.setColor(COLOR1);
                winnerInfoLabel.setEffect(shadow);
                winnerInfoLabel.setText(player1.getName() + " won the Game!!!");
                playAgainButton.setText(player2.getName() + " wants revenge...");
                break;
            case WINNER2:
                shadow.setColor(COLOR2);
                winnerInfoLabel.setEffect(shadow);
                winnerInfoLabel.setText(player2.getName() + " won the Game!!!");
                playAgainButton.setText(player1.getName() + " wants revenge...");
                break;
            case TIE:
                winnerInfoLabel.setText("It's a tie");
                playAgainEmotionLabel.setText("Mhhhh...");
                playAgainButton.setText("Let's play again...");
                break;
        }

        //register buttons
        playAgainButton.setOnAction(this::handlePlayAgain);
        toSetupScreenButton.setOnAction(this::handleToSetupScreen);

        return this.parent;
    }

    //app will destroy this GameOverController and show new InGameScreen
    // which starts a new Game with same Playernames (they are passed)
    private void handlePlayAgain(ActionEvent actionEvent) {
        app.showIngameScreen(player1.getName(), player2.getName());
    }

    //app will destroy this GameOverController and show a new SetupScreen
    private void handleToSetupScreen(ActionEvent actionEvent) {
        app.showSetupScreen();
    }



    @Override
    public void destroy() {
        this.phase = null;
        this.player1 = null;
        this.player2 = null;
        super.destroy();
    }
}
