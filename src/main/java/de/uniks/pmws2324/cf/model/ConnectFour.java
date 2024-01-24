package de.uniks.pmws2324.cf.model;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Collections;
import java.util.Collection;
import java.beans.PropertyChangeSupport;

public class ConnectFour
{
   public static final String PROPERTY_ACTIVE_PLAYER = "activePlayer";
   public static final String PROPERTY_FIRST_FIELD = "firstField";
   public static final String PROPERTY_PLAYERS = "players";
   private Player activePlayer;
   private Field firstField;
   private List<Player> players;
   protected PropertyChangeSupport listeners;

   public Player getActivePlayer()
   {
      return this.activePlayer;
   }

   public ConnectFour setActivePlayer(Player value)
   {
      if (Objects.equals(value, this.activePlayer))
      {
         return this;
      }

      final Player oldValue = this.activePlayer;
      this.activePlayer = value;
      this.firePropertyChange(PROPERTY_ACTIVE_PLAYER, oldValue, value);
      return this;
   }

   public Field getFirstField()
   {
      return this.firstField;
   }

   public ConnectFour setFirstField(Field value)
   {
      if (this.firstField == value)
      {
         return this;
      }

      final Field oldValue = this.firstField;
      if (this.firstField != null)
      {
         this.firstField = null;
         oldValue.setGame(null);
      }
      this.firstField = value;
      if (value != null)
      {
         value.setGame(this);
      }
      this.firePropertyChange(PROPERTY_FIRST_FIELD, oldValue, value);
      return this;
   }

   public List<Player> getPlayers()
   {
      return this.players != null ? Collections.unmodifiableList(this.players) : Collections.emptyList();
   }

   public ConnectFour withPlayers(Player value)
   {
      if (this.players == null)
      {
         this.players = new ArrayList<>();
      }
      if (!this.players.contains(value))
      {
         this.players.add(value);
         value.setGame(this);
         this.firePropertyChange(PROPERTY_PLAYERS, null, value);
      }
      return this;
   }

   public ConnectFour withPlayers(Player... value)
   {
      for (final Player item : value)
      {
         this.withPlayers(item);
      }
      return this;
   }

   public ConnectFour withPlayers(Collection<? extends Player> value)
   {
      for (final Player item : value)
      {
         this.withPlayers(item);
      }
      return this;
   }

   public ConnectFour withoutPlayers(Player value)
   {
      if (this.players != null && this.players.remove(value))
      {
         value.setGame(null);
         this.firePropertyChange(PROPERTY_PLAYERS, value, null);
      }
      return this;
   }

   public ConnectFour withoutPlayers(Player... value)
   {
      for (final Player item : value)
      {
         this.withoutPlayers(item);
      }
      return this;
   }

   public ConnectFour withoutPlayers(Collection<? extends Player> value)
   {
      for (final Player item : value)
      {
         this.withoutPlayers(item);
      }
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

   public void removeYou()
   {
      this.setFirstField(null);
      this.withoutPlayers(new ArrayList<>(this.getPlayers()));
      this.setActivePlayer(null);
   }
}
