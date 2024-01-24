package de.uniks.pmws2324.cf.model;
import java.beans.PropertyChangeSupport;

public class Field
{
   public static final String PROPERTY_TOKEN_ON_ME = "TokenOnMe";
   public static final String PROPERTY_TOKEN = "token";
   public static final String PROPERTY_GAME = "game";
   public static final String PROPERTY_BELOW = "below";
   public static final String PROPERTY_ABOVE = "above";
   public static final String PROPERTY_RIGHT = "right";
   public static final String PROPERTY_LEFT = "left";
   private boolean TokenOnMe;
   private Token token;
   private ConnectFour game;
   private Field below;
   private Field above;
   private Field right;
   private Field left;
   protected PropertyChangeSupport listeners;

   public boolean isTokenOnMe()
   {
      return this.TokenOnMe;
   }

   public Field setTokenOnMe(boolean value)
   {
      if (value == this.TokenOnMe)
      {
         return this;
      }

      final boolean oldValue = this.TokenOnMe;
      this.TokenOnMe = value;
      this.firePropertyChange(PROPERTY_TOKEN_ON_ME, oldValue, value);
      return this;
   }

   public Token getToken()
   {
      return this.token;
   }

   public Field setToken(Token value)
   {
      if (this.token == value)
      {
         return this;
      }

      final Token oldValue = this.token;
      if (this.token != null)
      {
         this.token = null;
         oldValue.setField(null);
      }
      this.token = value;
      if (value != null)
      {
         value.setField(this);
      }
      this.firePropertyChange(PROPERTY_TOKEN, oldValue, value);
      return this;
   }

   public ConnectFour getGame()
   {
      return this.game;
   }

   public Field setGame(ConnectFour value)
   {
      if (this.game == value)
      {
         return this;
      }

      final ConnectFour oldValue = this.game;
      if (this.game != null)
      {
         this.game = null;
         oldValue.setFirstField(null);
      }
      this.game = value;
      if (value != null)
      {
         value.setFirstField(this);
      }
      this.firePropertyChange(PROPERTY_GAME, oldValue, value);
      return this;
   }

   public Field getBelow()
   {
      return this.below;
   }

   public Field setBelow(Field value)
   {
      if (this.below == value)
      {
         return this;
      }

      final Field oldValue = this.below;
      if (this.below != null)
      {
         this.below = null;
         oldValue.setAbove(null);
      }
      this.below = value;
      if (value != null)
      {
         value.setAbove(this);
      }
      this.firePropertyChange(PROPERTY_BELOW, oldValue, value);
      return this;
   }

   public Field getAbove()
   {
      return this.above;
   }

   public Field setAbove(Field value)
   {
      if (this.above == value)
      {
         return this;
      }

      final Field oldValue = this.above;
      if (this.above != null)
      {
         this.above = null;
         oldValue.setBelow(null);
      }
      this.above = value;
      if (value != null)
      {
         value.setBelow(this);
      }
      this.firePropertyChange(PROPERTY_ABOVE, oldValue, value);
      return this;
   }

   public Field getRight()
   {
      return this.right;
   }

   public Field setRight(Field value)
   {
      if (this.right == value)
      {
         return this;
      }

      final Field oldValue = this.right;
      if (this.right != null)
      {
         this.right = null;
         oldValue.setLeft(null);
      }
      this.right = value;
      if (value != null)
      {
         value.setLeft(this);
      }
      this.firePropertyChange(PROPERTY_RIGHT, oldValue, value);
      return this;
   }

   public Field getLeft()
   {
      return this.left;
   }

   public Field setLeft(Field value)
   {
      if (this.left == value)
      {
         return this;
      }

      final Field oldValue = this.left;
      if (this.left != null)
      {
         this.left = null;
         oldValue.setRight(null);
      }
      this.left = value;
      if (value != null)
      {
         value.setRight(this);
      }
      this.firePropertyChange(PROPERTY_LEFT, oldValue, value);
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
      this.setToken(null);
      this.setGame(null);
      this.setBelow(null);
      this.setAbove(null);
      this.setRight(null);
      this.setLeft(null);
   }
}
