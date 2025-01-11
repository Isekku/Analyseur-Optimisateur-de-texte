package layout.layout_evaluation;
import java.util.List;


import java.util.Map;

import layout.KeyboardLayout;
import utils.Pair;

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

    public record ScoringWeights(
            double monogramWeight,
            double bigramWeight,
            double trigramWeight
    ) {}


    boolean isTrigram(String s,KeyboardLayout layout);
    boolean isBigram(String s,KeyboardLayout layout);


    //Permet de verifier si un trigramme devient un 4gramme a cause de l'utilisation de la majuscule
    boolean isToBigForLayout(String s,KeyboardLayout layout);

    boolean isCapsLetter(char c);

    double evaluate(List<Pair<String, Integer>> corpusList,KeyboardLayout layout);

    int realSize(String s, KeyboardLayout layout);

    Map<MovementType, Double> getMovementWeights();


    void setWeight(MovementType type, double weight);


    Map<MovementType, Integer> getMovementCounts();
}
