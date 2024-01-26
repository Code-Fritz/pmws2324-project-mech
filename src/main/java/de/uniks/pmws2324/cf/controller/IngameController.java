package de.uniks.pmws2324.cf.controller;

import de.uniks.pmws2324.cf.App;
import de.uniks.pmws2324.cf.Main;
import de.uniks.pmws2324.cf.service.GameService;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

import java.io.IOException;

public class IngameController extends Controller {

    private GameService gameService;

    public IngameController(App app) {
        super(app);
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
        //TODO buttons verknüpfen
        // methoden dafür schreiben ;
        //TODO initialwerte für labels
        //TODO PCLs

        return this.parent;
    }

    @Override
    public void destroy() {
        this.gameService = null;
        super.destroy();
    }
}
