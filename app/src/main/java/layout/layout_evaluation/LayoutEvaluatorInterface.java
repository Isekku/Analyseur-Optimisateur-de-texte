package layout.layout_evaluation;

import java.util.List;
import java.util.Map;

import Analyseur.ngram.UniGram;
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
        REDIRECT,               // Redirection acec index
        SAME_FINGER_SKIPGRAM,    // Même doigt avec une touche entre les deux
        SIMPLE_UNIGRAM,         // Cas simple dans les un gramme 
    }

    public boolean isLSB(Position first,String firstname, Position second, String secondname);
    public boolean isSFB(Position first,String firstname,Position second,String secondname);
    public boolean isScissors(Position first, Position second);
    public boolean isHandAlternation(Position first,String firstname, Position second, String secondname);
    public boolean isInwardRoll(Position first,String firstname, Position second, String secondname);
    public boolean isOutwardRoll(Position first,String firstname, Position second, String secondname);
    public boolean isBadRedirect(Position first,String firstname, Position second, String secondname,Position third,String thirdname);
    public boolean isRedirect(Position first,String firstname, Position second, String secondname,Position third,String thirdname);
    public boolean isSFK(Position first, Position second,Position third);
  
    public double calculateHandBalance(Pair<String, Integer> nGrams, KeyboardLayout layout);

    public double uniGramIteration(Pair<String, Integer> gram);

    public List<Pair<MovementType,Double>> biGramIteration(Pair<String, Integer> gram);

    public List<Pair<MovementType, Double>> triGramIteration(Pair<String, Integer> gram);


    Pair<MovementType, Double> getMovementWeights();

    void setWeight(MovementType type, double weight);

}
