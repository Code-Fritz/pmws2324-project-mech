package de.uniks.pmws2324.cf;

import de.uniks.pmws2324.cf.controller.*;
import de.uniks.pmws2324.cf.util.Phase;
import fr.brouillard.oss.cssfx.CSSFX;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import org.kordamp.bootstrapfx.BootstrapFX;


public class App extends Application {
    private Stage stage;
    private Controller myController;
    private Color colorPlayer1;
    private Color colorPlayer2;

    public Color getColorPlayer1() {
        return colorPlayer1;
    }

    public Color getColorPlayer2() {
        return colorPlayer2;
    }

    public void setColorPlayer1(Color colorPlayer1) {
        this.colorPlayer1 = colorPlayer1;
    }

    public void setColorPlayer2(Color colorPlayer2) {
        this.colorPlayer2 = colorPlayer2;
    }

    public Controller getMyController() {
        return myController;
    }

    //is called at the start of programm: shall show the Setup-Screen in its stage
    @Override
    public void start(Stage primaryStage) throws Exception {
        this.stage = primaryStage;
        stage.setTitle("ConnectFour");
        showSetupScreen();
        //TODO sorge dafür, dass starten setupscreen geladen wird
        // erstelle alle controller und ausgelagerte MEthoden (hier) zum anzeigen aller Szenen stage.show(andere szene(gerendert von Controller nach init()))
        // setze Größe der Stage nach Größe der Scene
        // position ebefalls noch kacke, weil verschoben
    }

    //public method to show SetupScreen from everywhere
    public void showSetupScreen()
    {
        cleanController();
        //set this.myController to new created SetupController
        this.myController = new SetupController(this);
        initRenderShowController();
    }

    //public method to show IngameScreen from everywhere
    public void showIngameScreen(String player1Name, String player2Name)
    {
        cleanController();
        //set this.myController to new created IngameController
        this.myController = new IngameController(this, player1Name, player2Name);
        initRenderShowController();

    }

    //public method to show IngameScreen from everywhere
    // for GamOverScreen relevant information has to be passed
    public void showGameOverScreen(Phase phase, String player1, String player2)
    {
        cleanController();
        //set this.myController to new created GameOverController
        this.myController = new GameOverController(this, phase, player1, player2);
        Platform.runLater(this::initRenderShowController);
    }

    //init, render and show current myController on this.stage
    //TODO hat es nochmal ein Problrm damit gegeben, dass der letzte Token nicht mehr angezeigt wurde?
    public void initRenderShowController()
    {
        myController.init();
        Scene scene = new Scene(myController.render());
        stage.close();
        stage.setScene(scene);
        scene.getStylesheets().add(BootstrapFX.bootstrapFXStylesheet());
        CSSFX.start();
        stage.show();
    }

    //deletes and destroys the current myController
    // should be used when switching scenes(&thereby controllers), so the old controllers get garbagecollected properly
    private void cleanController()
    {
        if (myController!=null)
        {
            myController.destroy();
            this.myController = null;
        }
    }

    @Override
    public void stop()
    {
        cleanController();
        this.stage = null;
    }
}
