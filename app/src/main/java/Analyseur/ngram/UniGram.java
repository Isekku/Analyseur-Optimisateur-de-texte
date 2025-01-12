package Analyseur.ngram;

import java.util.List;
import java.util.function.Predicate;

import layout.keyboard_layout.Key;
import layout.keyboard_layout.KeyboardLayoutInterface;
import utils.Pair;

/**
 * La classe UniGram implémente l'interface Ngram et représente un ensemble d'unigrammes
 * (séquences de un caractère) et leur fréquence associée, en fonction d'un layout de clavier spécifique.
 * Un unigramme est composé d'un seul caractère, et ce caractère peut être associé à des modifications
 * de touches (comme le Shift ou des touches optionnelles).
 * <p>
 * Cette classe permet d'analyser des unigrammes en fonction du layout de clavier, 
 * de vérifier si un unigramme est valide et d'accéder aux unigrammes stockés.
 * </p>
 */
public final class UniGram implements Ngram {
    
    /** Le layout de clavier utilisé pour l'analyse des unigrammes. */
    final KeyboardLayoutInterface workingLayout;
    
    /** Liste des paires d'unigrammes (chaîne de caractères et leur fréquence). */
    final List<Pair<String, Integer>> gram;

    /**
     * Constructeur de la classe UniGram.
     * 
     * @param workingLayout Le layout de clavier à utiliser pour l'analyse des unigrammes.
     * @param ngram La liste des unigrammes sous forme de paires (chaîne de caractères, fréquence).
     */
    public UniGram(KeyboardLayoutInterface workingLayout, List<Pair<String, Integer>> ngram) {
        this.workingLayout = workingLayout;
        this.gram = ngram(ngram);
    }

    /**
     * Vérifie si une paire donnée (représentant un unigramme) est valide selon le layout du clavier.
     * Un unigramme est valide si la longueur du mot est égale à 1 et que la touche correspondante
     * n'est ni Shift ni optionnelle.
     * 
     * @return Un prédicat qui vérifie si un unigramme est valide ou non.
     */
    @Override
    public Predicate<Pair<String, Integer>> isNgram() {
        return pair -> {
            String word = pair.getKey();
            Key key = workingLayout.findKey(word.charAt(0));
            if (key == null) {
                System.err.println("Caractère non trouvé dans le layout : " + word.charAt(0));
                return false;
            }
            return (word.length() == 1) && 
                   (!workingLayout.findKey(word.charAt(0)).isShift()) && 
                   (!workingLayout.findKey(word.charAt(0)).isOptional());
        };
    }

    /**
     * Retourne la liste des unigrammes (chaînes de caractères et fréquences).
     * 
     * @return La liste des unigrammes sous forme de paires (chaîne de caractères, fréquence).
     */
    @Override
    public List<Pair<String, Integer>> getNgram() {
        return gram;
    }

    /**
     * Retourne l'unigramme à un index donné sous forme d'une copie de la paire (chaîne de caractères, fréquence).
     * 
     * @param index L'index de l'unigramme à récupérer.
     * @return L'unigramme sous forme de paire (chaîne de caractères, fréquence).
     */
    @Override
    public Pair<String, Integer> getGram(int index) {
        return gram.get(index).copy();
    }
}
