package de.uniks.pmws2324.cf.model;
import java.beans.PropertyChangeSupport;

public class Token
{
   public static final String PROPERTY_OWNER = "owner";
   public static final String PROPERTY_FIELD = "field";
   private Player owner;
   private Field field;
   protected PropertyChangeSupport listeners;

   public Player getOwner()
   {
      return this.owner;
   }

   public Token setOwner(Player value)
   {
      if (this.owner == value)
      {
         return this;
      }

      final Player oldValue = this.owner;
      if (this.owner != null)
      {
         this.owner = null;
         oldValue.withoutPlacedTokens(this);
      }
      this.owner = value;
      if (value != null)
      {
         value.withPlacedTokens(this);
      }
      this.firePropertyChange(PROPERTY_OWNER, oldValue, value);
      return this;
   }

   public Field getField()
   {
      return this.field;
   }

   public Token setField(Field value)
   {
      if (this.field == value)
      {
         return this;
      }

      final Field oldValue = this.field;
      if (this.field != null)
      {
         this.field = null;
         oldValue.setToken(null);
      }
      this.field = value;
      if (value != null)
      {
         value.setToken(this);
      }
      this.firePropertyChange(PROPERTY_FIELD, oldValue, value);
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
      this.setOwner(null);
      this.setField(null);
   }
}
