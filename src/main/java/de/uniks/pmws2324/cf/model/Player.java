package de.uniks.pmws2324.cf.model;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Collections;
import java.util.Collection;
import java.beans.PropertyChangeSupport;

public class Player
{
   public static final String PROPERTY_NAME = "name";
   public static final String PROPERTY_COLOUR = "colour";
   public static final String PROPERTY_TOKENS_LEFT = "tokensLeft";
   public static final String PROPERTY_PLACED_TOKENS = "placedTokens";
   public static final String PROPERTY_GAME = "game";
   private String name;
   private String colour;
   private int tokensLeft;
   private List<Token> placedTokens;
   private ConnectFour game;
   protected PropertyChangeSupport listeners;

   public String getName()
   {
      return this.name;
   }

   public Player setName(String value)
   {
      if (Objects.equals(value, this.name))
      {
         return this;
      }

      final String oldValue = this.name;
      this.name = value;
      this.firePropertyChange(PROPERTY_NAME, oldValue, value);
      return this;
   }

   public String getColour()
   {
      return this.colour;
   }

   public Player setColour(String value)
   {
      if (Objects.equals(value, this.colour))
      {
         return this;
      }

      final String oldValue = this.colour;
      this.colour = value;
      this.firePropertyChange(PROPERTY_COLOUR, oldValue, value);
      return this;
   }

   public int getTokensLeft()
   {
      return this.tokensLeft;
   }

   public Player setTokensLeft(int value)
   {
      if (value == this.tokensLeft)
      {
         return this;
      }

      final int oldValue = this.tokensLeft;
      this.tokensLeft = value;
      this.firePropertyChange(PROPERTY_TOKENS_LEFT, oldValue, value);
      return this;
   }

   public List<Token> getPlacedTokens()
   {
      return this.placedTokens != null ? Collections.unmodifiableList(this.placedTokens) : Collections.emptyList();
   }

   public Player withPlacedTokens(Token value)
   {
      if (this.placedTokens == null)
      {
         this.placedTokens = new ArrayList<>();
      }
      if (!this.placedTokens.contains(value))
      {
         this.placedTokens.add(value);
         value.setOwner(this);
         this.firePropertyChange(PROPERTY_PLACED_TOKENS, null, value);
      }
      return this;
   }

   public Player withPlacedTokens(Token... value)
   {
      for (final Token item : value)
      {
         this.withPlacedTokens(item);
      }
      return this;
   }

   public Player withPlacedTokens(Collection<? extends Token> value)
   {
      for (final Token item : value)
      {
         this.withPlacedTokens(item);
      }
      return this;
   }

   public Player withoutPlacedTokens(Token value)
   {
      if (this.placedTokens != null && this.placedTokens.remove(value))
      {
         value.setOwner(null);
         this.firePropertyChange(PROPERTY_PLACED_TOKENS, value, null);
      }
      return this;
   }

   public Player withoutPlacedTokens(Token... value)
   {
      for (final Token item : value)
      {
         this.withoutPlacedTokens(item);
      }
      return this;
   }

   public Player withoutPlacedTokens(Collection<? extends Token> value)
   {
      for (final Token item : value)
      {
         this.withoutPlacedTokens(item);
      }
      return this;
   }

   public ConnectFour getGame()
   {
      return this.game;
   }

   public Player setGame(ConnectFour value)
   {
      if (this.game == value)
      {
         return this;
      }

      final ConnectFour oldValue = this.game;
      if (this.game != null)
      {
         this.game = null;
         oldValue.withoutPlayers(this);
      }
      this.game = value;
      if (value != null)
      {
         value.withPlayers(this);
      }
      this.firePropertyChange(PROPERTY_GAME, oldValue, value);
      return this;
   }

   public boolean firePropertyChange(String propertyName, Object oldValue, Object newValue)
   {
      if (this.listeners != null)
      {
         this.listeners.firePropertyChange(propertyName, oldValue, newValue);
         return true;
      }
      return false;
   }

   public PropertyChangeSupport listeners()
   {
      if (this.listeners == null)
      {
         this.listeners = new PropertyChangeSupport(this);
      }
      return this.listeners;
   }

   @Override
   public String toString()
   {
      final StringBuilder result = new StringBuilder();
      result.append(' ').append(this.getName());
      result.append(' ').append(this.getColour());
      return result.substring(1);
   }

   public void removeYou()
   {
      this.withoutPlacedTokens(new ArrayList<>(this.getPlacedTokens()));
      this.setGame(null);
   }
}
