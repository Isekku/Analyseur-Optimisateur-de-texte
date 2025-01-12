package layout.keyboard_layout;
import java.util.Objects;

import utils.Finger;

public class Key {

    protected final boolean alphabetical; // Pour les lettres de l'alphabet 
    protected final boolean shift;// Vrai si le nom donné est obtenue grâce l'activation de shift 
    protected final char name;
    protected final boolean optional;
    protected final Finger finger;
    protected final boolean rest;
    //certains characters sont possble avec une touche optionelle (la touche ctrl par exemple ou option sur mac )

    public Key(boolean shift, char name, boolean optional,Finger finger,boolean rest) {
        this.shift = shift;
        this.name = name;
        this.optional = optional;
        this.alphabetical = name >=97 && name <= 122; 
        this.finger = finger;
        this.rest = rest;
    }

    public Finger getFinger(){
        return finger;
    }

    public boolean isRest(){
        return rest;
    }

    public boolean isShift(){
        return shift;
    }

    public boolean isOptional(){
        return optional;
    }

    public char getName(){
        return name;
    }

    public boolean isAlphabetical(){
        return alphabetical;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Key key = (Key) o;
        return  shift == key.shift && name == key.name;
    }

    @Override
    public int hashCode() {
        return Objects.hash(shift, name);
    }

    @Override
    public String toString(){
        return "["+name+" : "+shift+"]";
    }
}
