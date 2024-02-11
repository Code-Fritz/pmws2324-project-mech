package de.uniks.pmws2324.cf.controller;

import de.uniks.pmws2324.cf.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.TextField;

import java.io.IOException;

import static de.uniks.pmws2324.cf.Constants.*;

public class SetupController extends Controller {
    @FXML
    CheckBox memoryModeBox;
    @FXML
    ColorPicker colourPicker2;
    @FXML
    ColorPicker colourPicker1;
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
        //set standard colors
        colourPicker1.setValue(STANDARDCOLOR1);
        colourPicker2.setValue(STANDARDCOLOR2);
        //register SetOnActions for ColorPickers, to assure 2 Players can't pick the same color
        colourPicker1.setOnAction((colorChosen)-> {resetToStandard();} );
        colourPicker2.setOnAction((colorChosen)-> {resetToStandard();} );
        //
        memoryModeBox.setOnAction((boxClicked)-> {setMemoryMode();} );
        //register buttons
        startGameButton.setOnAction(this::handleNewGame);
        return this.parent;
    }


    private void setMemoryMode() {
        if (memoryModeBox.isSelected())
        {
            colourPicker1.setValue(MEMORYMODECOLOR);
            colourPicker2.setValue(MEMORYMODECOLOR);
            colourPicker1.setDisable(true);
            colourPicker2.setDisable(true);
        }
        else{
            colourPicker1.setValue(STANDARDCOLOR1);
            colourPicker2.setValue(STANDARDCOLOR2);
            colourPicker1.setDisable(false);
            colourPicker2.setDisable(false);
        }
    }

    //is called everytime a PLayer choses a color via a ColorPicker
    // if the two PLayers chose the same color, it resets them to standardColor
    private void resetToStandard() {
        if(colourPicker1.getValue().equals(colourPicker2.getValue()))
        {
            colourPicker1.setValue(STANDARDCOLOR1);
            colourPicker2.setValue(STANDARDCOLOR2);
            System.out.println("The two players chose the same color. Please choose again...");
        }
    }

    //Pressing the startGameButton will get the app to destroy this SetupController and show new InGameScreen
    // which starts a new Game with the passed playernames
    // those are fetched from the 2 textfields
    private void handleNewGame(ActionEvent actionEvent)
    {
        app.setColorPlayer1(colourPicker1.getValue());
        app.setColorPlayer2(colourPicker2.getValue());
        if(player1Textfield.getText().isEmpty() && player2Textfield.getText().isEmpty())
        {
            app.showIngameScreen(Constants.STANDARDNAME1, Constants.STANDARDNAME2);
        }
        else if (player1Textfield.getText().isEmpty() && !player2Textfield.getText().isEmpty()){
            app.showIngameScreen(STANDARDNAME1, player2Textfield.getText());
        }
        else if (!player1Textfield.getText().isEmpty() && player2Textfield.getText().isEmpty()){
            app.showIngameScreen(player1Textfield.getText(), STANDARDNAME2);
        }else {
            app.showIngameScreen(player1Textfield.getText(), player2Textfield.getText());
        }
    }
}
