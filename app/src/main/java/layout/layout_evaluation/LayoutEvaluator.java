package layout.layout_evaluation;

import java.util.List;

import layout.keyboard_layout.KeyboardLayout;
import utils.Finger;
import utils.Pair;

/**
 * La classe LayoutEvaluator évalue les mouvements du clavier pour une disposition donnée.
 * Elle effectue des calculs pour déterminer si certaines configurations de touches ou de mouvements entre les touches respectent certaines règles.
 */
public class LayoutEvaluator implements LayoutEvaluatorInterface {

    protected final KeyboardLayout keyboardLayout;

    /**
     * Constructeur de la classe LayoutEvaluator.
     * 
     * @param keyboardLayout L'instance de la disposition du clavier à évaluer.
     */
    public LayoutEvaluator(KeyboardLayout keyboardLayout) {
        this.keyboardLayout = keyboardLayout;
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
    @Override
    public boolean isLSB(Position first, String firstname, Position second, String secondname) {
        if (firstname.equals("maj") || firstname.equals("opt")) {
            return keyboardLayout.findKey(secondname.charAt(0)).getFinger().equals(Finger.LITTLE)
                    && first.isSameHand(5, second)
                    && first.y != second.y && first.x == second.x;
        } else {
            return keyboardLayout.findKey(firstname.charAt(0)).getFinger().equals(keyboardLayout.findKey(secondname.charAt(0)).getFinger())
                    && first.isSameHand(5, second)
                    && first.y != second.y && first.x == second.x;
        }
    }

    /**
     * Vérifie si le mouvement entre deux positions de touches correspond à un mouvement de ciseaux.
     * Un mouvement de ciseaux se produit lorsque les touches sont alignées verticalement, mais avec des lignes différentes.
     * 
     * @param first La première position de la touche.
     * @param second La deuxième position de la touche.
     * @return true si le mouvement est un mouvement de ciseaux, sinon false.
     */
    @Override
    public boolean isScissors(Position first, Position second) {
        return first.x == second.x && first.y != second.y;
    }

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
    @Override
    public boolean isHandAlternation(Position first, String firstname, Position second, String secondname) {
        return !first.isSameHand(5, second);
    }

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
    @Override
    public boolean isInwardRoll(Position first, String firstname, Position second, String secondname) {
        if (first.isSameHand(5, second)) {
            if (isLSB(first, firstname, second, secondname) || isScissors(first, second)) {
                return false;
            } else {
                if (firstname.equals("maj") || firstname.equals("opt")) {
                    return !(keyboardLayout.findKey(secondname.charAt(0)).getFinger().equals(Finger.LITTLE))
                            && first.y > second.y;
                } else {
                    return !(keyboardLayout.findKey(firstname.charAt(0)).getFinger().equals(keyboardLayout.findKey(secondname.charAt(0)).getFinger()))
                            && first.y > second.y;
                }
            }
        }
        return false;
    }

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
    @Override
    public boolean isOutwardRoll(Position first, String firstname, Position second, String secondname) {
        if (first.isSameHand(5, second)) {
            if (isLSB(first, firstname, second, secondname) || isScissors(first, second)) {
                return false;
            } else {
                if (firstname.equals("maj") || firstname.equals("opt")) {
                    return !(keyboardLayout.findKey(secondname.charAt(0)).getFinger().equals(Finger.LITTLE))
                            && first.y < second.y;
                } else {
                    return !(keyboardLayout.findKey(firstname.charAt(0)).getFinger().equals(keyboardLayout.findKey(secondname.charAt(0)).getFinger()))
                            && first.y < second.y;
                }
            }
        }
        return false;
    }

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
    @Override
    public boolean isBadRedirect(Position first, String firstname, Position second, String secondname, Position third, String thirdname) {
        String[] l = { firstname, secondname, thirdname };
        boolean index = false;
        for (String name : l) {
            if (!(name.equals("maj") || name.equals("opt"))) {
                if (keyboardLayout.findKey(name.charAt(0)).getFinger().equals(Finger.INDEX)) {
                    index = true;
                    break;
                }
            }
        }

        return first.x == second.x && first.y == second.y &&
                first.isSameHand(5, second) && second.isSameHand(5, third) &&
                first.y > second.y && second.y > third.y && !index;
    }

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
    @Override
    public boolean isRedirect(Position first, String firstname, Position second, String secondname, Position third, String thirdname) {
        String[] l = { firstname, secondname, thirdname };
        boolean index = false;
        for (String name : l) {
            if (!(name.equals("maj") || name.equals("opt"))) {
                if (keyboardLayout.findKey(name.charAt(0)).getFinger().equals(Finger.INDEX)) {
                    index = true;
                    break;
                }
            }
        }

        return first.x == second.x && first.y == second.y &&
                first.isSameHand(5, second) && second.isSameHand(5, third) &&
                first.y > second.y && second.y > third.y && index;
    }

    /**
     * Vérifie si le mouvement entre deux touches correspond à un "Same Finger Backward" (SFB).
     * Cela se produit lorsque les touches sont tapées avec le même doigt et déplacées vers l'arrière.
     * 
     * @param first La première position de la touche.
     * @param firstname Le nom de la première touche.
     * @param second La deuxième position de la touche.
     * @param secondname Le nom de la deuxième touche.
     * @return true si le mouvement est un "Same Finger Backward", sinon false.
     */
    @Override
    public boolean isSFB(Position first, String firstname, Position second, String secondname) {
        if (first.isSameHand(5, second)) {
            if (firstname.equals("maj") || firstname.equals("opt")) {
                return (keyboardLayout.findKey(secondname.charAt(0)).getFinger().equals(Finger.LITTLE));
            } else {
                return (keyboardLayout.findKey(firstname.charAt(0)).getFinger().equals(keyboardLayout.findKey(secondname.charAt(0)).getFinger()));
            }
        } else {
            return false;
        }
    }

    /**
     * Vérifie si le mouvement implique une transition de doigt d'une touche à une autre avec un mouvement Kinematic.
     * 
     * @param first La première position de la touche.
     * @param second La deuxième position de la touche.
     * @param third La troisième position de la touche.
     * @return true si le mouvement est un "Same Finger Kinematic", sinon false.
     */
    @Override
    public boolean isSFK(Position first, Position second, Position third) {
        return first.isSameHand(5, second) && !(first.isSameHand(5, third));
    }

    @Override
    public double uniGramIteration(Pair<String, Integer> gram) {
        return 1;
    }

    @Override
    public Pair<MovementType, Double> getMovementWeights() {
        throw new UnsupportedOperationException("Unimplemented method 'getMovementWeights'");
    }

    @Override
    public void setWeight(MovementType type, double weight) {
        throw new UnsupportedOperationException("Unimplemented method 'setWeight'");
    }

    @Override
    public double calculateHandBalance(Pair<String, Integer> nGrams, KeyboardLayout layout) {
        throw new UnsupportedOperationException("Unimplemented method 'calculateHandBalance'");
    }

    @Override
    public List<Pair<MovementType, Double>> biGramIteration(Pair<String, Integer> gram) {
        throw new UnsupportedOperationException("Unimplemented method 'biGramIteration'");
    }

    @Override
    public List<Pair<MovementType, Double>> triGramIteration(Pair<String, Integer> gram) {
        throw new UnsupportedOperationException("Unimplemented method 'triGramIteration'");
    }
}
