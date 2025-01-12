package utils;

/**
 * La classe {@code Pair} représente une paire d'objets génériques.
 * Chaque instance de cette classe contient une clé et une valeur associée.
 * Elle fournit des méthodes pour accéder à ces éléments, les copier et les afficher sous forme de chaîne de caractères.
 *
 * @param <K> Le type de la clé.
 * @param <V> Le type de la valeur.
 */
public class Pair<K, V> {
    private final K key;   // La clé de la paire
    private final V value; // La valeur de la paire

    /**
     * Crée une nouvelle paire avec la clé et la valeur spécifiées.
     *
     * @param key La clé de la paire.
     * @param value La valeur associée à la clé.
     */
    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    /**
     * Retourne la clé de la paire.
     *
     * @return La clé de la paire.
     */
    public K getKey() {
        return key;
    }

    /**
     * Retourne la valeur associée à la clé de la paire.
     *
     * @return La valeur de la paire.
     */
    public V getValue() {
        return value;
    }

    /**
     * Crée une copie exacte de la paire actuelle.
     *
     * @return Une nouvelle paire ayant la même clé et la même valeur que l'originale.
     */
    public Pair<K,V> copy() {
        return new Pair<K,V>(key, value);
    }

    /**
     * Retourne une représentation sous forme de chaîne de caractères de la paire.
     * La chaîne est formatée comme "(clé, valeur)".
     *
     * @return Une chaîne représentant la paire.
     */
    @Override
    public String toString() {
        return "(" + key.toString() + ", " + value.toString() + ")";
    }
}
