package layout.layout_evaluation;

import java.util.List;

import layout.keyboard_layout.KeyboardLayout;
import utils.Pair;

/**
 * L'interface LayoutEvaluatorInterface définit les méthodes permettant d'évaluer les mouvements entre les touches d'un clavier
 * pour une disposition donnée. Elle permet d'analyser différents types de mouvements, de calculer l'équilibre des mains et d'effectuer
 * des itérations pour les n-grams.
 */
public interface LayoutEvaluatorInterface {

    /**
     * Enumération des différents types de mouvements qui peuvent être évalués.
     */
    enum MovementType {
        SAME_FINGER_BIGRAM,      // Même doigt utilisé deux fois de suite
        LATERAL_STRETCH_BIGRAM,  // Extension latérale
        SCISSORS,                // Mouvement en ciseaux
        HAND_ALTERNATION,        // Alternance entre les mains
        INWARD_ROLL,             // Roulement vers l'intérieur
        OUTWARD_ROLL,            // Roulement vers l'extérieur
        BAD_REDIRECT,            // Mauvaise redirection (sans index)
        REDIRECT,               // Redirection avec index
        SAME_FINGER_SKIPGRAM,    // Même doigt avec une touche entre les deux
        SIMPLE_UNIGRAM,         // Cas simple dans les unigrams
    }

    /**
     * Vérifie si le mouvement entre deux positions de touches correspond à un "Little finger Same hand Backward" (LSB).
     * Un tel mouvement se produit lorsque les touches sont tapées avec le petit doigt de la même main et qu'il y a un déplacement vers l'arrière sur la même colonne.
     * 
     * @param first La première position de la touche.
     * @param firstname Le nom de la première touche.
     * @param second La deuxième position de la touche.
     * @param secondname Le nom de la deuxième touche.
     * @return true si le mouvement est valide, sinon false.
     */
    public boolean isLSB(Position first, String firstname, Position second, String secondname);

    /**
     * Vérifie si le mouvement entre deux positions de touches correspond à un "Same Finger Backward" (SFB).
     * Cela se produit lorsque les touches sont tapées avec le même doigt et déplacées vers l'arrière.
     * 
     * @param first La première position de la touche.
     * @param firstname Le nom de la première touche.
     * @param second La deuxième position de la touche.
     * @param secondname Le nom de la deuxième touche.
     * @return true si le mouvement est un "Same Finger Backward", sinon false.
     */
    public boolean isSFB(Position first, String firstname, Position second, String secondname);

    /**
     * Vérifie si le mouvement entre deux positions de touches correspond à un mouvement de ciseaux.
     * Un mouvement de ciseaux se produit lorsque les touches sont alignées verticalement, mais avec des lignes différentes.
     * 
     * @param first La première position de la touche.
     * @param second La deuxième position de la touche.
     * @return true si le mouvement est un mouvement de ciseaux, sinon false.
     */
    public boolean isScissors(Position first, Position second);

    /**
     * Vérifie si le mouvement entre deux touches implique une alternance de mains.
     * Une alternance de mains se produit lorsque les touches sont tapées avec des mains différentes.
     * 
     * @param first La première position de la touche.
     * @param firstname Le nom de la première touche.
     * @param second La deuxième position de la touche.
     * @param secondname Le nom de la deuxième touche.
     * @return true si les touches sont tapées avec des mains différentes, sinon false.
     */
    public boolean isHandAlternation(Position first, String firstname, Position second, String secondname);

    /**
     * Vérifie si le mouvement entre les deux touches correspond à un "Inward Roll" (roulement vers l'intérieur).
     * Ce mouvement est valide si les touches sont tapées avec la même main, et si certaines conditions sont remplies.
     * 
     * @param first La première position de la touche.
     * @param firstname Le nom de la première touche.
     * @param second La deuxième position de la touche.
     * @param secondname Le nom de la deuxième touche.
     * @return true si le mouvement est un "Inward Roll", sinon false.
     */
    public boolean isInwardRoll(Position first, String firstname, Position second, String secondname);

    /**
     * Vérifie si le mouvement entre les deux touches correspond à un "Outward Roll" (roulement vers l'extérieur).
     * Ce mouvement est valide si les touches sont tapées avec la même main, et si certaines conditions sont remplies.
     * 
     * @param first La première position de la touche.
     * @param firstname Le nom de la première touche.
     * @param second La deuxième position de la touche.
     * @param secondname Le nom de la deuxième touche.
     * @return true si le mouvement est un "Outward Roll", sinon false.
     */
    public boolean isOutwardRoll(Position first, String firstname, Position second, String secondname);

    /**
     * Vérifie si le mouvement entre trois positions de touches correspond à un mauvais redirectionnement.
     * Cela implique un mouvement où les positions sont alignées verticalement, mais dans un ordre inversé.
     * 
     * @param first La première position de la touche.
     * @param firstname Le nom de la première touche.
     * @param second La deuxième position de la touche.
     * @param secondname Le nom de la deuxième touche.
     * @param third La troisième position de la touche.
     * @param thirdname Le nom de la troisième touche.
     * @return true si le mouvement est un mauvais redirectionnement, sinon false.
     */
    public boolean isBadRedirect(Position first, String firstname, Position second, String secondname, Position third, String thirdname);

    /**
     * Vérifie si le mouvement entre trois positions de touches correspond à un redirectionnement valide.
     * Un redirectionnement implique que les touches sont tapées dans un ordre spécifique avec un certain doigt.
     * 
     * @param first La première position de la touche.
     * @param firstname Le nom de la première touche.
     * @param second La deuxième position de la touche.
     * @param secondname Le nom de la deuxième touche.
     * @param third La troisième position de la touche.
     * @param thirdname Le nom de la troisième touche.
     * @return true si le mouvement est un redirectionnement valide, sinon false.
     */
    public boolean isRedirect(Position first, String firstname, Position second, String secondname, Position third, String thirdname);

    /**
     * Vérifie si le mouvement implique une transition de doigt d'une touche à une autre avec un mouvement Kinematic.
     * 
     * @param first La première position de la touche.
     * @param second La deuxième position de la touche.
     * @param third La troisième position de la touche.
     * @return true si le mouvement est un "Same Finger Kinematic", sinon false.
     */
    public boolean isSFK(Position first, Position second, Position third);

    /**
     * Calcule l'équilibre des mains basé sur des n-grams.
     * 
     * @param nGrams Les n-grams utilisés pour le calcul.
     * @param layout La disposition du clavier.
     * @return L'équilibre des mains calculé.
     */
    public double calculateHandBalance(Pair<String, Integer> nGrams, KeyboardLayout layout);

    /**
     * Effectue une itération sur un unigramme.
     * 
     * @param gram Le gramme à itérer.
     * @return Le résultat de l'itération.
     */
    public double uniGramIteration(Pair<String, Integer> gram);

    /**
     * Effectue une itération sur un bigramme.
     * 
     * @param gram Le bigramme à itérer.
     * @return La liste des résultats de l'itération sur le bigramme.
     */
    public List<Pair<MovementType, Double>> biGramIteration(Pair<String, Integer> gram);

    /**
     * Effectue une itération sur un trigramme.
     * 
     * @param gram Le trigramme à itérer.
     * @return La liste des résultats de l'itération sur le trigramme.
     */
    public List<Pair<MovementType, Double>> triGramIteration(Pair<String, Integer> gram);

    /**
     * Récupère les poids associés aux différents types de mouvements.
     * 
     * @return Un objet Pair contenant le type de mouvement et son poids associé.
     */
    Pair<MovementType, Double> getMovementWeights();

    /**
     * Définit les poids associés aux types de mouvements.
     * 
     * @param type Le type de mouvement.
     * @param weight Le poids associé à ce type de mouvement.
     */
    void setWeight(MovementType type, double weight);
}
