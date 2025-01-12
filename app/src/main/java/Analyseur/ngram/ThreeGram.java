package Analyseur.ngram;

import java.util.List;
import java.util.function.Predicate;

import layout.keyboard_layout.Key;
import layout.keyboard_layout.KeyboardLayoutInterface;
import utils.Pair;

/**
 * La classe ThreeGram implémente l'interface Ngram et représente un ensemble de trigrammes
 * (séquences de trois caractères) et leur fréquence associée, en fonction d'un layout de clavier spécifique.
 * Un trigramme est composé de trois caractères, et chaque caractère peut être associé à des modifications
 * de touches (comme le Shift ou des touches optionnelles).
 * <p>
 * Cette classe permet d'analyser des trigrammes en fonction du layout de clavier, 
 * de vérifier si un trigramme est valide et d'accéder aux trigrammes stockés.
 * </p>
 */
public final class ThreeGram implements Ngram {
    
    /** Le layout de clavier utilisé pour l'analyse des trigrammes. */
    final KeyboardLayoutInterface workingLayout;
    
    /** Liste des paires de trigrammes (chaîne de caractères et leur fréquence). */
    final List<Pair<String, Integer>> gram;

    /**
     * Constructeur de la classe ThreeGram.
     * 
     * @param workingLayout Le layout de clavier à utiliser pour l'analyse des trigrammes.
     * @param ngram La liste des trigrammes sous forme de paires (chaîne de caractères, fréquence).
     */
    public ThreeGram(KeyboardLayoutInterface workingLayout, List<Pair<String, Integer>> ngram) {
        this.workingLayout = workingLayout;
        this.gram = ngram(ngram);
    }

    /**
     * Vérifie si une paire donnée (représentant un trigramme) est valide selon le layout du clavier.
     * Un trigramme est valide si le nombre de touches modifiées (Shift ou optionnelles) plus la longueur du mot
     * est égal à 3.
     * 
     * @return Un prédicat qui vérifie si un trigramme est valide ou non.
     */
    @Override
    public Predicate<Pair<String, Integer>> isNgram() {
        return pair -> {
            String word = pair.getKey();
            int count = 0;
            for (char c : word.toCharArray()) {
                Key key = workingLayout.findKey(c);
                if (key == null) {
                    //System.out.println("Caractère non trouvé dans le layout : " + c);
                    return false;
                }
            
                if (key.isShift()) count++;
                if (key.isOptional()) count++;
            }
            return count + word.length() == 3;
        };
    }

    /**
     * Retourne la liste des trigrammes (chaînes de caractères et fréquences).
     * 
     * @return La liste des trigrammes sous forme de paires (chaîne de caractères, fréquence).
     */
    @Override
    public List<Pair<String, Integer>> getNgram() {
        return gram;
    }

    /**
     * Retourne le trigramme à un index donné sous forme d'une copie de la paire (chaîne de caractères, fréquence).
     * 
     * @param index L'index du trigramme à récupérer.
     * @return Le trigramme sous forme de paire (chaîne de caractères, fréquence).
     */
    @Override
    public Pair<String, Integer> getGram(int index) {
        return gram.get(index).copy();
    }
}
