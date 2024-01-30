package de.uniks.pmws2324.cf.controller;

import de.uniks.pmws2324.cf.*;
import de.uniks.pmws2324.cf.service.GameService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.io.IOException;

public class SetupController extends Controller {
    @FXML
    TextField player1Textfield;
    @FXML
    TextField player2Textfield;
    @FXML
    Button startGameButton;

    public SetupController(App app) {
        super(app);
    }

    @Override
    public void init() {
        //FXML-file of Setup-Screen is loaded and saved in parent
        final FXMLLoader loader = new FXMLLoader(Main.class.getResource("view/Setup.fxml"));
        loader.setControllerFactory(c -> this);
        try {
            this.parent = loader.load();
        } catch (IOException e) {
            System.err.println("Setup-FXML could not get loaded...");
            throw new RuntimeException(e);
        }
    }

    @Override
    public Parent render() {
        //set initial Textfield-Text
        player1Textfield.setPromptText("Type a name...");
        player2Textfield.setPromptText("Type a name....");
        //register buttons
        startGameButton.setOnAction(this::handleNewGame);
        return this.parent;
    }

    //Pressing the startGameButton will get the app to destroy this SetupController and show new InGameScreen
    // which starts a new Game with the passed playernames
    // those are fetched from the 2 textfields
    private void handleNewGame(ActionEvent actionEvent)
    {
        app.showIngameScreen(player1Textfield.getText(), player2Textfield.getText());
    }
}
