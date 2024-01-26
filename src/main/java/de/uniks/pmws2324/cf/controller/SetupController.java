package de.uniks.pmws2324.cf.controller;

import de.uniks.pmws2324.cf.*;
import de.uniks.pmws2324.cf.service.GameService;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

import java.io.IOException;

public class SetupController extends Controller {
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
        //TODO buttons verknüpfen
        // methoden dafür schreiben ;

        return this.parent;
    }
}
