package layout.keyboard_layout;

import java.util.Objects;

import utils.Finger;

/**
 * La classe {@code Key} représente une touche d'un clavier avec des informations sur sa position, 
 * son état (shift, optionnel, etc.), et son association à un doigt pour une utilisation ergonomique.
 * <p>
 * Elle permet de définir des touches alphabétiques ou non, ainsi que de spécifier si une touche est activée 
 * avec la touche {@code Shift} ou est optionnelle (par exemple, la touche Ctrl ou Option sur Mac).
 * </p>
 */
public class Key {

    /** Indique si la touche est alphabétique (lettres de l'alphabet). */
    protected final boolean alphabetical;

    /** Indique si la touche est obtenue avec la touche Shift activée. */
    protected final boolean shift;

    /** Le nom ou caractère associé à la touche. */
    protected final char name;

    /** Indique si la touche est optionnelle (par exemple, Ctrl ou Option sur Mac). */
    protected final boolean optional;

    /** Le doigt associé à la touche pour une utilisation ergonomique. */
    protected final Finger finger;

    /** Indique si la touche est utilisée pour reposer le doigt sans action (par exemple, touche de repos). */
    protected final boolean rest;

    /**
     * Constructeur de la classe {@code Key}.
     * 
     * @param shift La valeur indiquant si la touche est obtenue avec {@code Shift} activé.
     * @param name Le caractère ou nom de la touche.
     * @param optional La valeur indiquant si la touche est optionnelle (par exemple, touche Ctrl).
     * @param finger Le doigt associé à la touche pour une utilisation ergonomique.
     * @param rest La valeur indiquant si la touche est utilisée pour reposer le doigt sans action.
     */
    public Key(boolean shift, char name, boolean optional, Finger finger, boolean rest) {
        this.shift = shift;
        this.name = name;
        this.optional = optional;
        this.alphabetical = name >= 97 && name <= 122;  // Vrai si la touche est une lettre minuscule.
        this.finger = finger;
        this.rest = rest;
    }

    /**
     * Retourne le doigt associé à cette touche pour une utilisation ergonomique.
     * 
     * @return Le doigt associé à la touche.
     */
    public Finger getFinger() {
        return finger;
    }

    /**
     * Indique si cette touche est utilisée comme touche de repos, sans action.
     * 
     * @return {@code true} si la touche est une touche de repos, sinon {@code false}.
     */
    public boolean isRest() {
        return rest;
    }

    /**
     * Indique si cette touche est obtenue avec la touche {@code Shift} activée.
     * 
     * @return {@code true} si la touche nécessite {@code Shift}, sinon {@code false}.
     */
    public boolean isShift() {
        return shift;
    }

    /**
     * Indique si cette touche est optionnelle (par exemple, Ctrl ou Option sur Mac).
     * 
     * @return {@code true} si la touche est optionnelle, sinon {@code false}.
     */
    public boolean isOptional() {
        return optional;
    }

    /**
     * Retourne le caractère ou nom associé à cette touche.
     * 
     * @return Le nom ou caractère de la touche.
     */
    public char getName() {
        return name;
    }

    /**
     * Indique si cette touche est alphabétique (lettres de l'alphabet).
     * 
     * @return {@code true} si la touche est une lettre alphabétique, sinon {@code false}.
     */
    public boolean isAlphabetical() {
        return alphabetical;
    }

    /**
     * Compare cette touche avec un autre objet pour vérifier si elles sont égales.
     * Deux touches sont considérées égales si elles ont le même nom et le même état {@code Shift}.
     * 
     * @param o L'objet à comparer.
     * @return {@code true} si les touches sont égales, sinon {@code false}.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Key key = (Key) o;
        return shift == key.shift && name == key.name;
    }

    /**
     * Retourne le code de hachage pour cette touche.
     * Le code de hachage est basé sur l'état {@code Shift} et le nom de la touche.
     * 
     * @return Le code de hachage de cette touche.
     */
    @Override
    public int hashCode() {
        return Objects.hash(shift, name);
    }

    /**
     * Retourne une représentation sous forme de chaîne de caractères de cette touche,
     * incluant le nom de la touche et son état {@code Shift}.
     * 
     * @return La chaîne de caractères représentant cette touche.
     */
    @Override
    public String toString() {
        return "[" + name + " : " + shift + "]";
    }
}
