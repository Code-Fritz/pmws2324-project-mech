package de.uniks.pmws2324.cf;

import de.uniks.pmws2324.cf.controller.*;
import de.uniks.pmws2324.cf.model.Player;
import de.uniks.pmws2324.cf.util.Phase;
import fr.brouillard.oss.cssfx.CSSFX;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.HBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import org.kordamp.bootstrapfx.BootstrapFX;

public class App extends Application {
    private Stage stage;
    private Controller myController;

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
        // TODO implement
        //showGameOverScreen(Phase.WINNER1, new Player().setName("1"), new Player().setName("2"));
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
    public void showGameOverScreen(Phase phase, Player player1, Player player2)
    {
        cleanController();
        //set this.myController to new created GameOverController
        this.myController = new GameOverController(this, phase, player1, player2);
        Platform.runLater(this::initRenderShowController);
    }

    //init, render and show current myController on this.stage
    public void initRenderShowController()
    {
        myController.init();
        Scene scene = new Scene(myController.render());
        //TODO schauen ob notwendig
        // scene.getStylesheets().add(BootstrapFX.bootstrapFXStylesheet());
        // CSSFX.start();
        stage.setScene(scene);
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
