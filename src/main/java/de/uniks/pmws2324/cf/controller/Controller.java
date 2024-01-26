package de.uniks.pmws2324.cf.controller;

import de.uniks.pmws2324.cf.App;

import javafx.scene.Parent;

//Class is abstract for all Controllers in the controller package
public abstract class Controller {
    public App app;
    //TODO check gameservice dürfen nicht alle controller haben i guess: nur Ingame braucht den
    // dann wegnehmen
    //public GameService gameService;
    public Parent parent;


    public Controller(App app)
    {
        this.app = app;
        //TODO siehe oben zl this.gameService = gameService;
    }

    //abstract stuff has to be overwritten in other Controllerclasses

    //connect to FXML(loading),
    public abstract void init();

    //returns showable stuff which has to go into the scene (gets displayed later on stage)
    // register PCls, register buttons, ...
    public abstract Parent render();


    public void destroy()
    {
        this.app = null;
        //TODO zl s.o. this.gameService = null;
    }
}
