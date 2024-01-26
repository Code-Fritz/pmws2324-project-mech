package de.uniks.pmws2324.cf.controller;

import de.uniks.pmws2324.cf.App;
import de.uniks.pmws2324.cf.service.GameService;

//Class is abstract for all Controllers in the controller package
public abstract class Controller {
    public App app;
    public GameService gameService;

    public Controller(App app, GameService gameService)
    {
        this.app = app;
        this.gameService = gameService;
    }

}
