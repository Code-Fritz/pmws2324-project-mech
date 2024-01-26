package de.uniks.pmws2324.cf.controller;

import de.uniks.pmws2324.cf.App;
import static de.uniks.pmws2324.cf.Constants.*;
import de.uniks.pmws2324.cf.Main;
import de.uniks.pmws2324.cf.model.Field;
import de.uniks.pmws2324.cf.service.GameService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.ColorPicker;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;

import javax.naming.Context;
import java.io.IOException;
import java.util.Objects;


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
        //draw Gameboard on the Canvas for the first time
        drawGameBoard();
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

    //because it isn't possible to manipulate things drawn on the canvas in the past,
    // canvas is cleared, to draw changed situation completely new
    private void cleanCanvas() {
        GraphicsContext context = gameBoardCanvas.getGraphicsContext2D();
        context.setFill(COLOREMPTY);
        context.fillRect(0,0,gameBoardCanvas.getWidth(),gameBoardCanvas.getHeight());
    }

    private void drawGameBoard()
    {
        //save CanvasHeight & CanvasWidth for relative dimensions
        double cH = gameBoardCanvas.getHeight();
        double cW= gameBoardCanvas.getWidth();
        cleanCanvas();
        GraphicsContext context = gameBoardCanvas.getGraphicsContext2D();
        //draw blue gameboard in relation to Canvas size
        context.setFill(Color.rgb(160,180,200));
        context.setStroke(Color.rgb(59,110,246));
        context.setLineWidth(1);
        context.fillRoundRect(cW/9,cH/6,cW/9*7, cH/6*4,10,10);
        context.strokeRoundRect(cW/9,cH/6,cW/9*7, cH/6*4,10,10);
        context.fillRoundRect(cW/15,cH/6+cH/6*4-10,cW/15*13, cH/10,cH/12,cH/12);
        context.strokeRoundRect(cW/15,cH/6+cH/6*4-10,cW/15*13, cH/10,cH/12,cH/12);
        //draw Field/Tokens by differentiating between free Field, Token from Player1, Token from PLayer2
        // positions & dimensions are relative to Canvas size
        Field actF = gameService.getConnectFour().getFirstField();
        int tokenWidth = (int) ((cW/9*7)/COLUMNS/4*3);
        int tokenGap = (int) (((cH/6*4)-(ROWS*tokenWidth))/ROWS);
        for (int c = 0; c < COLUMNS; c++)
        {
            for (int i = 0 ; i < c; i++)
            {
                actF = actF.getRight();
            }
            int actX = (int) ((cW/9)+(tokenWidth/4)+(c*(tokenWidth/3*4)));
            for (int r = 0; r < ROWS; r++)
            {
                int actY = (int) ((cH/6)+(tokenGap/2)+(r*(tokenWidth+tokenGap)));
                if ( Objects.isNull(actF.getToken()) ) {
                    context.setFill(COLOREMPTY);
                    context.setStroke(Color.BLACK);
                } else if (actF.getToken().getOwner() == gameService.getConnectFour().getPlayers().get(0)) {
                    context.setFill(COLOR1);
                }else if (actF.getToken().getOwner() == gameService.getConnectFour().getPlayers().get(1)) {
                    context.setFill(COLOR2);
                }
                context.fillRoundRect(actX,actY,tokenWidth, tokenWidth,tokenWidth,tokenWidth);
                actF = actF.getBelow();
            }
            actF = gameService.getConnectFour().getFirstField();
        }
    }

    @Override
    public void destroy() {
        this.gameService = null;
        super.destroy();
    }
}
