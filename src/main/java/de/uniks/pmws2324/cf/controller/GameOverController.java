package de.uniks.pmws2324.cf.controller;

import de.uniks.pmws2324.cf.App;
import de.uniks.pmws2324.cf.Main;
import de.uniks.pmws2324.cf.model.Player;
import de.uniks.pmws2324.cf.util.*;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

import java.io.IOException;

public class GameOverController extends Controller{

    private Phase phase;
    private Player winner;
    private Player loser;

    public GameOverController(App app, Phase phase, Player winner, Player loser) {
        super(app);
        this.phase = phase;
        this.winner = winner;
        this.loser = loser;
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
    public Parent render() {
        //TODO buttons verknüpfen
        // methoden dafür schreiben ;
        //TODO initialwerte für labels

        return this.parent;
    }

    @Override
    public void destroy() {
        this.phase = null;
        this.winner = null;
        this.loser = null;
        super.destroy();
    }
}
