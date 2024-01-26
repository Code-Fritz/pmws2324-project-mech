package de.uniks.pmws2324.cf.controller;

import de.uniks.pmws2324.cf.App;
import de.uniks.pmws2324.cf.Main;
import de.uniks.pmws2324.cf.service.GameService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Button;
import javafx.scene.text.Text;

import java.io.IOException;

public class IngameController extends Controller {

    @FXML
    Canvas gameBoardCanvas;
    @FXML
    Text turnInfoLabel;
    @FXML
    Text player1NameLabel;
    @FXML
    Text player1ColourLabel;
    @FXML
    Text player2NameLabel;
    @FXML
    Text player2ColourLabel;
    @FXML
    Button returnToSetupButton;
    @FXML
    Button saveButton;

    private GameService gameService;

    public IngameController(App app, String player1Name, String player2Name) {
        super(app);
        //new Game is created in datamodel (initGame), accessible through gameService
        gameService = new GameService().initGame(player1Name, player2Name);
        //Todo hier schönes neues Spiel mit den beiden Playernamen erstellen

    }

    @Override
    public void init() {
        //FXML-file of Ingame-Screen is loaded and saved in parent
        final FXMLLoader loader = new FXMLLoader(Main.class.getResource("view/Ingame.fxml"));
        loader.setControllerFactory(c -> this);
        try {
            this.parent = loader.load();
        } catch (IOException e) {
            System.err.println("Ingame-FXML could not get loaded...");
            throw new RuntimeException(e);
        }
    }

    @Override
    public Parent render() {
        //set initial Labelvalues
        refresh();
        //register buttons
        returnToSetupButton.setOnAction(this::handleReturnToSetup);
        saveButton.setOnAction(this::handleSaveGame);
        //TODO buttons verknüpfen
        // methoden dafür schreiben ;
        //TODO initialwerte für labels
        //TODO PCLs

        return this.parent;
    }

    //returnToSetupButton will cause the destruction of this IngameController(thereby also the Gameservice....the Game)
    // a new SetupScreen will be shown
    private void handleReturnToSetup(ActionEvent actionEvent) {
        app.showSetupScreen();
    }

    private void handleSaveGame(ActionEvent actionEvent) {
        //TODO implement laden und speichern eines SPiels
    }

    //method sets LabelValues and shall be called if relevant attributes change in datamodel
    private void refresh() {
        turnInfoLabel.setText("It's " + gameService.getConnectFour().getActivePlayer().getName() + "'s turn...");
        player1NameLabel.setText("Player: " + gameService.getConnectFour().getPlayers().get(0).getName());
        player2NameLabel.setText("Player: " + gameService.getConnectFour().getPlayers().get(1).getName());
        player1ColourLabel.setText("Colour: " + gameService.getConnectFour().getPlayers().get(0).getColour());
        player2ColourLabel.setText("Colour: " + gameService.getConnectFour().getPlayers().get(1).getColour());
    }

    @Override
    public void destroy() {
        this.gameService = null;
        super.destroy();
    }
}
