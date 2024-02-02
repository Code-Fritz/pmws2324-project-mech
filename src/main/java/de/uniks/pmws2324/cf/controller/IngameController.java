package de.uniks.pmws2324.cf.controller;


import de.uniks.pmws2324.cf.App;
import static de.uniks.pmws2324.cf.Constants.*;

import de.uniks.pmws2324.cf.Main;
import de.uniks.pmws2324.cf.model.ConnectFour;
import de.uniks.pmws2324.cf.model.Field;
import de.uniks.pmws2324.cf.service.GameService;
import de.uniks.pmws2324.cf.util.PCLTriple;
import de.uniks.pmws2324.cf.util.Phase;
import javafx.animation.AnimationTimer;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.effect.DropShadow;
import javafx.scene.effect.Effect;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Text;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.IOException;
import java.util.*;


public class IngameController extends Controller {

    @FXML
    Circle icon1Background;
    @FXML
    Circle icon2Background;
    @FXML
    Button giveUpButton;
    @FXML
    Text player1TokensLeftLabel;
    @FXML
    Text player2TokensLeftLabel;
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

    private boolean gameOver = false;
    private GameService gameService;
    //List to store all registered PropertyChangeListeners with its Properties and Objects
    // for removal in destroy()
    private List<PCLTriple> pcls = new ArrayList<>();

    public IngameController(App app, String player1Name, String player2Name) {
        super(app);
        //new Game is created in datamodel (initGame), accessible through gameService
        gameService = new GameService().initGame(player1Name, player2Name);
    }

    public GameService getGameService() {
        return gameService;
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
        refresh(null);
        //set backgroundcolours of playerIcons
        icon1Background.setFill(app.getColorPlayer1());
        icon2Background.setFill(app.getColorPlayer2());
        //draws Gameboard onto the Canvas every frame from now on
        refreshAnimation.start();
        //register buttons
        returnToSetupButton.setOnAction(this::handleReturnToSetup);
        giveUpButton.setOnAction(this::handleGiveUp);
        //clicking on the gameboard runs handleMouseClick and passes it the Click-Coordinates
        gameBoardCanvas.setOnMouseClicked(mouseEvent -> handleMouseClick(mouseEvent.getX(), mouseEvent.getY()));
        //create new PCL, register it on ConnectFour-Object, save PCL-Triple for removal
        // will refresh all labels
        // one PCL is enough, because after Token is set ActivePlayer is always changed
        PropertyChangeListener handleActivePlayerChange = this::refresh;
        gameService.getConnectFour().listeners().addPropertyChangeListener(gameService.getConnectFour().PROPERTY_ACTIVE_PLAYER, handleActivePlayerChange);
        pcls.add(new PCLTriple(gameService.getConnectFour().PROPERTY_ACTIVE_PLAYER, handleActivePlayerChange, gameService.getConnectFour()));
        return this.parent;
    }

    //opens GameOverScreen and passes current player as looser
    private void handleGiveUp(ActionEvent actionEvent)
    {
        if (gameService.getConnectFour().getActivePlayer()==gameService.getConnectFour().getPlayers().get(0))
        {
            app.showGameOverScreen(Phase.WINNER2, gameService.getConnectFour().getPlayers().get(0).getName(), gameService.getConnectFour().getPlayers().get(1).getName());
        }
        else {
            app.showGameOverScreen(Phase.WINNER1, gameService.getConnectFour().getPlayers().get(0).getName(), gameService.getConnectFour().getPlayers().get(1).getName());
        }
    }


    //Timer necessary for delay, needs to be canceled in destroy()
    Timer delay = new Timer();
    //this method handles the interaction of the users via mouseclicks on Canvas and the datamodel
    // its called, everytime the user clicks on the Canvas
    // it places Tokens in the right Column and shows GameOverScreen if finishMove() returns something different from Phase.Game
    // this happens with a delay, to give the users time to watch gameboard
    // boolean gameOver helps, that during delay no other Token is placed
    private void handleMouseClick(double x, double y) {
        for (int i = 1 ; i <= COLUMNS; i++)
        {
            //if conditions checks, whether x-coordinate of MouseClick was in column i
            // and if y-coordinate was on gameboard
            if (x > (gameBoardCanvas.getWidth()/9)+ (i-1)*((7*gameBoardCanvas.getWidth())/(9*COLUMNS)) + 1
                    && x < (gameBoardCanvas.getWidth()/9)+ (i)*((7*gameBoardCanvas.getWidth())/(9*COLUMNS)) - 1
                    && y > gameBoardCanvas.getHeight()/9
                    && y < gameBoardCanvas.getHeight()*7/9
                    && !gameOver)
            {
                //Token is placed in clicked Column, if that was successful, placeToken() returns true
                if (gameService.placeToken(i))
                {
                    //finish Move alternates PLayers & returns the Phase
                    Phase afterClick = gameService.finishMove();
                    //incase Phase isn't GAME, GameOverScreen is shown after delay
                    if (afterClick != Phase.GAME)
                    {
                        //assures that no Tokens can be placed anymore in this game
                        gameOver = true;
                        turnInfoLabel.setText("Game is over...please wait...");
                        turnInfoLabel.setEffect(new DropShadow());

                        delay.schedule(new TimerTask() {
                            @Override
                            public void run() {
                                app.showGameOverScreen(afterClick, gameService.getConnectFour().getPlayers().get(0).getName(), gameService.getConnectFour().getPlayers().get(1).getName());
                            }
                        },DELAYGAMEOVER);
                    }
                }
            }
        }
    }

    //returnToSetupButton will cause the destruction of this IngameController(thereby also the Gameservice....the Game)
    // a new SetupScreen will be shown
    private void handleReturnToSetup(ActionEvent actionEvent) {
        app.showSetupScreen();
    }

    //after .start(): calls drawGameBoard every FXFrame until .stop()
    // way to react to Datamodelchanges with the Canvas
    private AnimationTimer refreshAnimation= new AnimationTimer(){
        @Override
        public void handle(long l)
        {
            drawGameBoard();
        }
    };

    //method sets LabelValues and shall be called if relevant attributes change in datamodel
    private void refresh(PropertyChangeEvent propertyChangeEvent) {
        turnInfoLabel.setText("It's " + gameService.getConnectFour().getActivePlayer().getName() + "'s turn...");
        player1NameLabel.setText("Player: " + gameService.getConnectFour().getPlayers().get(0).getName());
        player2NameLabel.setText("Player: " + gameService.getConnectFour().getPlayers().get(1).getName());
        player1ColourLabel.setText("Colour: " + gameService.getConnectFour().getPlayers().get(0).getColour());
        player2ColourLabel.setText("Colour: " + gameService.getConnectFour().getPlayers().get(1).getColour());
        player1TokensLeftLabel.setText( (TOKENSPERPLAYER - gameService.getConnectFour().getPlayers().get(0).getPlacedTokens().size()) + " Tokens left");
        player2TokensLeftLabel.setText( (TOKENSPERPLAYER - gameService.getConnectFour().getPlayers().get(1).getPlacedTokens().size()) + " Tokens left");
    }

    //because it isn't possible to manipulate things, drawn on the canvas in the past,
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
        context.fillRoundRect(cW/9,cH/9,cW/9*7, (cH/6*4)+20,10,10);
        context.strokeRoundRect(cW/9,cH/9,cW/9*7, (cH/6*4)+20,10,10);
        context.fillRoundRect(cW/15,cH*7/9+10,cW/15*13, cH/10,cH/12,cH/12);
        context.strokeRoundRect(cW/15,cH*7/9+10,cW/15*13, cH/10,cH/12,cH/12);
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
                int actY = (int) ((cH/9)+(tokenGap)+(r*(tokenWidth+tokenGap)));
                if ( Objects.isNull(actF.getToken()) ) {
                    context.setFill(COLOREMPTY);
                    context.setStroke(Color.BLACK);
                } else if (actF.getToken().getOwner() == gameService.getConnectFour().getPlayers().get(0)) {
                    context.setFill(app.getColorPlayer1());
                }else if (actF.getToken().getOwner() == gameService.getConnectFour().getPlayers().get(1)) {
                    context.setFill(app.getColorPlayer2());
                }
                context.fillRoundRect(actX,actY,tokenWidth, tokenWidth,tokenWidth,tokenWidth);
                actF = actF.getBelow();
            }
            actF = gameService.getConnectFour().getFirstField();
        }
    }

    @Override
    public void destroy() {
        //removal of all registered PCLs
        for (PCLTriple pclTriple : pcls) {
            if (pclTriple.object() instanceof ConnectFour)
            {
                ((ConnectFour) pclTriple.object()).listeners().removePropertyChangeListener(pclTriple.property(), pclTriple.listener());
            }
        }
        //delayTimer(for Delay between winning and GameOverScreen)
        delay.cancel();
        delay.purge();
        delay = null;
        //AnimationTimer (updates Canvas every frame)
        this.refreshAnimation.stop();
        this.refreshAnimation = null;
        //connection to datamodel
        this.gameService = null;
        super.destroy();
    }
}
