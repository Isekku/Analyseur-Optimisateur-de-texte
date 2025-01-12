package utils;

/**
 * L'énumération {@code Finger} représente les doigts utilisés pour saisir les touches d'un clavier.
 * Elle inclut les doigts courants pour la saisie au clavier : INDEX, MIDDLE, RING, LITTLE et THUMB.
 * Des méthodes utilitaires sont fournies pour déterminer quel doigt est associé à une touche et pour vérifier si une touche correspond à une position de repos.
 */
public enum Finger {
    INDEX,   // Doigt index
    MIDDLE,  // Doigt majeur
    RING,    // Doigt annulaire
    LITTLE,  // Doigt auriculaire
    THUMB;   // Pouce

    /**
     * Retourne le doigt correspondant à un caractère donné.
     * Cette méthode associe un caractère représentant une touche à un doigt de la main. Par exemple, '1' et 'A' correspondent au pouce.
     *
     * @param s Le caractère représentant la touche à analyser.
     * @return Le doigt correspondant à la touche donnée.
     * @throws IllegalArgumentException Si le caractère n'est pas valide.
     */
    public static Finger getFinger(char s) {
        switch (s) {
            case '1', 'A':
                return THUMB;   // Le pouce pour '1' ou 'A'
            case '2', 'B':
                return INDEX;   // L'index pour '2' ou 'B'
            case '3', 'C':
                return MIDDLE;  // Le majeur pour '3' ou 'C'
            case '4', 'D':
                return RING;    // L'annulaire pour '4' ou 'D'
            case '5', 'E':
                return LITTLE;  // L'auriculaire pour '5' ou 'E'
            default:
                throw new IllegalArgumentException("Invalid finger: " + s); // Si le caractère n'est pas valide
        }
    }

    /**
     * Vérifie si une touche correspond à une position de repos pour un doigt.
     * Les touches de repos sont définies pour être entre les caractères 'A' et 'E'.
     *
     * @param s Le caractère représentant la touche à analyser.
     * @return true si la touche est une touche de repos, sinon false.
     */
    public static boolean isRest(char s) {
        return s >= 65 && s <= 69; // 'A' = 65 et 'E' = 69 en ASCII
    }
}
