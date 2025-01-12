package layout.layout_evaluation;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import Analyseur.ngram.BiGram;
import Analyseur.ngram.Ngram;
import Analyseur.ngram.ThreeGram;
import Analyseur.ngram.UniGram;
import layout.keyboard_layout.Key;
import layout.keyboard_layout.KeyboardLayoutInterface;
import utils.Finger;
import utils.Pair;


/**
 * La classe LayoutEvaluator évalue les mouvements du clavier pour une disposition donnée.
 * Elle effectue des calculs pour déterminer si certaines configurations de touches ou de mouvements entre les touches respectent certaines règles.
 */
public class LayoutEvaluator implements LayoutEvaluatorInterface {

    protected final KeyboardLayoutInterface keyboardLayout;

    /**
     * Constructeur de la classe LayoutEvaluator.
     * 
     * @param keyboardLayout L'instance de la disposition du clavier à évaluer.
     */
    public LayoutEvaluator(KeyboardLayoutInterface keyboardLayout) {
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

    /**
     * Calcule le poids du mouvement unigramme associé à un {@link Pair} de type {@link String} et {@link Integer}.
     * 
     * @param gram Le bigramme à analyser, sous forme de paire (clé, valeur).
     * @return Le poids du mouvement unigramme sous forme d'un {@code double}.
     */
    @Override
    public double uniGramIteration(Pair<String, Integer> gram){
        char key = gram.getKey().charAt(0);
        Position pos  = keyboardLayout.getLayout().get(key).getValue();
        Position restPos = keyboardLayout.getFingerRest(pos);

        return pos.distance(restPos);
    }

    /**
     * Calcule les différents types de mouvements possibles dans un bigramme et retourne leurs poids respectifs.
     * 
     * @param gram Le bigramme à analyser.
     * @return Une liste de paires de type {@link MovementType} et {@code double} représentant les mouvements
     * et leurs poids associés.
     */
    @Override
    public List<Pair<MovementType, Double>> biGramIteration(Pair<String, Integer> gram) {
        List<Pair<MovementType, Double>> movements = new ArrayList<>();
        String bigram = gram.getKey();
        // (maj + letter)
        String first, second;
        Position firstPos, secondPos;

        Key special = keyboardLayout.findKey(gram.getKey().charAt(0));
        
        if (special.isShift()) {
            //SI on a une majsucule 
            first = "maj";
            second = bigram;
            firstPos = keyboardLayout.getLayout().get(bigram.charAt(0)).getValue();
            secondPos = keyboardLayout.getShift();
        } else if(special.isOptional()){
            //SI on a une option
            first = "opt";
            second = bigram;
            firstPos = keyboardLayout.getLayout().get(bigram.charAt(0)).getValue();
            secondPos = keyboardLayout.getOption();
        }else if (bigram.length() == 2) {
            // Normal sinon 
            first = String.valueOf(bigram.charAt(0));
            second = String.valueOf(bigram.charAt(1));
            firstPos = keyboardLayout.getLayout().get(first.charAt(0)).getValue();
            secondPos = keyboardLayout.getLayout().get(second.charAt(0)).getValue();
        } else {
            return movements;  // Si c'est invalide la liste est vide 
        }
    
        // Check for each movement type
        if (isSFB(firstPos, first, secondPos, second)) {
            movements.add(new Pair<>(MovementType.SAME_FINGER_BIGRAM, firstPos.distance(secondPos)));
        }
        
        if (isLSB(firstPos, first, secondPos, second)) {
            movements.add(new Pair<>(MovementType.LATERAL_STRETCH_BIGRAM, firstPos.distance(secondPos)));
        }
        
        if (isScissors(firstPos, secondPos)) {
            movements.add(new Pair<>(MovementType.SCISSORS, firstPos.distance(secondPos)));
        }
        
        if (isHandAlternation(firstPos, first, secondPos, second)) {
            movements.add(new Pair<>(MovementType.HAND_ALTERNATION, firstPos.distance(secondPos)));
        }
        
        if (isInwardRoll(firstPos, first, secondPos, second)) {
            movements.add(new Pair<>(MovementType.INWARD_ROLL, firstPos.distance(secondPos)));
        }
        
        if (isOutwardRoll(firstPos, first, secondPos, second)) {
            movements.add(new Pair<>(MovementType.OUTWARD_ROLL, firstPos.distance(secondPos)));
        }
    
        return movements;
    }
        
    /**
     * Calcule les différents types de mouvements possibles dans un trigramme et retourne leurs poids respectifs.
     * 
     * @param gram Le trigramme à analyser.
     * @return Une liste de paires de type {@link MovementType} et {@code double} représentant les mouvements
     * et leurs poids associés.
     */
    @Override
    public List<Pair<MovementType, Double>> triGramIteration(Pair<String, Integer> gram) {
        List<Pair<MovementType, Double>> movements = new ArrayList<>();

        String first; 
        String second; 
        String third; 
    
        Position firstPos; 
        Position secondPos; 
        Position thirdPos; 

        String trigram = gram.getKey();
        
        if (trigram.length() != 3) {
            Key special = keyboardLayout.findKey(gram.getKey().charAt(0));
            if(special.isShift()&&special.isOptional()){
                first = "opt";
                second = "maj";
                third = trigram;
                firstPos = keyboardLayout.getShift();
                secondPos = keyboardLayout.getOption();
                thirdPos = keyboardLayout.getLayout().get(third.charAt(0)).getValue();
            }
            else if(special.isShift()){
                    first = "maj";
                    firstPos = keyboardLayout.getShift();
                    second = String.valueOf(trigram.charAt(0));
                    secondPos = keyboardLayout.getLayout().get(second.charAt(0)).getValue();
                    third = String.valueOf(trigram.charAt(1));
                    thirdPos= keyboardLayout.getLayout().get(second.charAt(0)).getValue();
            }
            else if(special.isOptional()){
                    first = "opt";
                    firstPos = keyboardLayout.getOption();
                    second = String.valueOf(trigram.charAt(0));
                    secondPos = keyboardLayout.getLayout().get(second.charAt(0)).getValue();
                    third = String.valueOf(trigram.charAt(1));
                    thirdPos= keyboardLayout.getLayout().get(second.charAt(0)).getValue();

                    
            }else{
                Key special2 = keyboardLayout.findKey(gram.getKey().charAt(1));
                    first = String.valueOf(trigram.charAt(0));
                    if(special2.isShift()){
                        first =String.valueOf(trigram.charAt(0));
                        firstPos= keyboardLayout.getLayout().get(first.charAt(0)).getValue();
                        second = "maj";
                        secondPos = keyboardLayout.getShift();
                        third = String.valueOf(trigram.charAt(1));
                        thirdPos= keyboardLayout.getLayout().get(second.charAt(0)).getValue();
                    }else{
                            first = String.valueOf(trigram.charAt(0));
                            firstPos= keyboardLayout.getLayout().get(first.charAt(0)).getValue();
                            second = "opt";
                            secondPos = keyboardLayout.getOption();
                            third = String.valueOf(trigram.charAt(1));
                            thirdPos= keyboardLayout.getLayout().get(second.charAt(0)).getValue();
                        }
                    }
                }
            
        else{
            first= String.valueOf(trigram.charAt(0));
            second= String.valueOf(trigram.charAt(1));
            third= String.valueOf(trigram.charAt(2));
    
            firstPos= keyboardLayout.getLayout().get(first.charAt(0)).getValue();
            secondPos= keyboardLayout.getLayout().get(second.charAt(0)).getValue();
            thirdPos= keyboardLayout.getLayout().get(third.charAt(0)).getValue();
        }
        
        // Vérifier les mouvements spécifiques aux trigrammes
        if (isBadRedirect(firstPos, first, secondPos, second, thirdPos, third)) {
            movements.add(new Pair<>(MovementType.BAD_REDIRECT, 
                firstPos.distance(secondPos) + secondPos.distance(thirdPos)));
        }
        if (isRedirect(firstPos, first, secondPos, second, thirdPos, third)) {
            movements.add(new Pair<>(MovementType.REDIRECT, 
                firstPos.distance(secondPos) + secondPos.distance(thirdPos)));
        }
        if (isSFK(firstPos, secondPos, thirdPos)) {
            movements.add(new Pair<>(MovementType.SAME_FINGER_SKIPGRAM, 
                firstPos.distance(secondPos) + secondPos.distance(thirdPos)));
        }
    
        return movements;
    }
    
    public double nGramEvaluation(Ngram ngram){
        double score = 0;

        List<Pair<String, Integer>> parcourir = ngram.getNgram();
        for(int i=0;i<parcourir.size();i++){
            List<Pair<MovementType, Double>> movements;
            if(ngram instanceof BiGram){
                movements = biGramIteration(parcourir.get((i)));
            }else {
                
                movements = triGramIteration(parcourir.get((i)));
            }

        // Parcourir chaque mouvement et additionner le score
        for (Pair<MovementType, Double> movement : movements) {
            score += (movement.getValue() * getMovementWeights().get(movement.getKey()))/ngram.getGram(i).getValue();
        }
        }
        return score;
    }

    public double uniGramEvaluation(UniGram unigram){
        double score = 0;

        List<Pair<String, Integer>> parcourir = unigram.getNgram();
        for(int i=0;i<parcourir.size();i++){
            score  += uniGramIteration(unigram.getGram(i));
        
        }
        return score;
    }


    public double totalEvaluationScore(UniGram uniGram, BiGram biGram, ThreeGram trigram) {
        double scoreUniGram = uniGramEvaluation(uniGram);
        double scoreBiGram = nGramEvaluation(biGram);
        double scoreTriGram = nGramEvaluation(trigram);

        return (scoreUniGram*0.2)/uniGram.getNgram().size() + (scoreBiGram*0.4)/biGram.getNgram().size() + (scoreTriGram*0.6)/trigram.getNgram().size() ;
    }

    /**
     * Méthode non implémentée pour obtenir les poids des mouvements.
     * 
     * @return Une paire contenant le type de mouvement et le poids associé.
     * @throws UnsupportedOperationException Si la méthode n'est pas implémentée.
     */
    @Override
    public Map<MovementType, Double> getMovementWeights() {
        return Map.of(
            MovementType.SAME_FINGER_BIGRAM, 0.9,
            MovementType.LATERAL_STRETCH_BIGRAM, 0.85,
            MovementType.SCISSORS, 0.88,
            MovementType.HAND_ALTERNATION, 0.2,
            MovementType.INWARD_ROLL, 0.1,
            MovementType.OUTWARD_ROLL, 0.3,
            MovementType.BAD_REDIRECT, 0.95,
            MovementType.REDIRECT, 0.75,
            MovementType.SAME_FINGER_SKIPGRAM, 0.92,
            MovementType.SIMPLE_UNIGRAM, 0.5
        );
    }
}
