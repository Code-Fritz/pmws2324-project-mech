package de.uniks.pmws2324.cf.util;

import java.beans.PropertyChangeListener;

//elegant way to store PropertyChangeListeners with its Properties and Objects which there are registered on
public record PCLTriple(
        String property,
        PropertyChangeListener listener,
        Object object) {
}
