package layout_evaluation;
import java.util.List;

import java.util.Map;

interface LayoutEvaluatorInterface {

    enum MovementType {
        SAME_FINGER_BIGRAM,      // Même doigt utilisé deux fois de suite
        LATERAL_STRETCH_BIGRAM,  // Extension latérale
        SCISSORS,                // Mouvement en ciseaux
        HAND_ALTERNATION,        // Alternance entre les mains
        INWARD_ROLL,             // Roulement vers l'intérieur
        OUTWARD_ROLL,            // Roulement vers l'extérieur
        BAD_REDIRECT,            // Mauvaise redirection (sans index)
        SAME_FINGER_SKIPGRAM,    // Même doigt avec une touche entre les deux
        LEFT_HAND_USAGE,         // Utilisation main gauche
        RIGHT_HAND_USAGE         // Utilisation main droite
    }



    boolean isTrigram(String s);


    //Permet de verifier si un trigramme devient un 4gramme a cause de l'utilisation de la majuscule
    boolean isToBigForLayout(String s,KeyboardLayout layout);

    boolean isCapsLetter(char c);

    double evaluate(List<Pair<String, Integer>> corpusList);

    /**
     * Réinitialise les compteurs des types de mouvements analysés.
     */
    void resetCounts();

    /**
     * Retourne les poids actuellement assignés à chaque type de mouvement.
     * @return Une map associant les types de mouvements à leurs poids.
     */
    Map<MovementType, Double> getWeightsByMovement();

    /**
     * Modifie le poids d'un type de mouvement spécifique.
     * @param type Le type de mouvement dont le poids doit être modifié.
     * @param weight Le nouveau poids à attribuer.
     */
    void setWeight(MovementType type, double weight);

    /**
     * Retourne les compteurs des types de mouvements observés lors de l'analyse.
     * @return Une map associant les types de mouvements à leurs occurrences.
     */
    Map<MovementType, Integer> getMovementCounts();
}
