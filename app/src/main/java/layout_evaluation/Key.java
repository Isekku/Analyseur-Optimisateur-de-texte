package layout_evaluation;
import java.util.Objects;

public class Key {

    protected final boolean alphabetical; // Pour les lettres de l'alphabet 
    protected final boolean shift;// Vrai si le nom donné est obtenue grâce l'activation de shift 
    protected final char name;

    public Key(boolean shift, char name) {
        this.shift = shift;
        this.name = name;
        this.alphabetical = name >=97 && name <= 122; 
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

}
