package de.uniks.pmws2324.cf.model;

import org.fulib.builder.ClassModelDecorator;
import org.fulib.builder.ClassModelManager;
import org.fulib.builder.reflect.Link;


import java.util.List;

public class GenModel implements ClassModelDecorator {
    class ConnectFour
    {
        //ConnectFour-References
        Player activePlayer;
        @Link ("game")
        List<Player> players;
        @Link ("game")
        Field firstField;
    }

    class Player
    {
        //Player-Attributes
        String name;
        //TODO überprüfen, was notwendig?
        String colour;
        int tokensLeft;
        //Player-References
        @Link ("players")
        ConnectFour game;
        @Link ("owner")
        List<Token> placedTokens;
    }

    class Field
    {
        //Field-Attributes
        boolean TokenOnMe;
        //Field-References
        @Link ("firstField")
        ConnectFour game;
        @Link ("field")
        Token token;
        //Field-Structure
        @Link ("above")
        Field below;
        @Link ("below")
        Field above;
        @Link ("left")
        Field right;
        @Link ("right")
        Field left;
    }

    class Token
    {
        //Token-References
        @Link ("placedTokens")
        Player owner;
        @Link("token")
        Field field;
    }

    @Override
    public void decorate(ClassModelManager m) {
        m.haveNestedClasses(GenModel.class);
    }
}
