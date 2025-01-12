package Analyseur.ngram;

import java.util.List;
import java.util.function.Predicate;

import layout.keyboard_layout.Key;
import layout.keyboard_layout.KeyboardLayoutInterface;
import utils.Pair;

/**
 * La classe BiGram implémente l'interface Ngram et représente un ensemble de bigrammes
 * (séquences de deux caractères) et leur fréquence associée, en fonction d'un layout de clavier spécifique.
 * Un bigramme est composé de deux caractères, et chaque caractère peut être associé à des modifications
 * de touches (comme le Shift ou des touches optionnelles).
 * <p>
 * Cette classe permet d'analyser des bigrammes en fonction du layout de clavier, 
 * de vérifier si un bigramme est valide et d'accéder aux bigrammes stockés.
 * </p>
 */
public final class BiGram implements Ngram {
    
    /** Le layout de clavier utilisé pour l'analyse des bigrammes. */
    final KeyboardLayoutInterface workingLayout;
    
    /** Liste des paires de bigrammes (chaîne de caractères et leur fréquence). */
    final List<Pair<String, Integer>> gram;

    /**
     * Constructeur de la classe BiGram.
     * 
     * @param workingLayout Le layout de clavier à utiliser pour l'analyse des bigrammes.
     * @param ngram La liste des bigrammes sous forme de paires (chaîne de caractères, fréquence).
     */
    public BiGram(KeyboardLayoutInterface workingLayout, List<Pair<String, Integer>> ngram) {
        this.workingLayout = workingLayout;
        this.gram = ngram(ngram);
    }

    /**
     * Vérifie si une paire donnée (représentant un bigramme) est valide selon le layout du clavier.
     * Un bigramme est valide si le nombre de touches modifiées (Shift ou optionnelles) plus la longueur du mot
     * est égal à 2.
     * 
     * @return Un prédicat qui vérifie si un bigramme est valide ou non.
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
            return count + word.length() == 2;
        };
    }

    /**
     * Retourne la liste des bigrammes (chaînes de caractères et fréquences).
     * 
     * @return La liste des bigrammes sous forme de paires (chaîne de caractères, fréquence).
     */
    @Override
    public List<Pair<String, Integer>> getNgram() {
        return gram;
    }

    /**
     * Retourne le bigramme à un index donné sous forme d'une copie de la paire (chaîne de caractères, fréquence).
     * 
     * @param index L'index du bigramme à récupérer.
     * @return Le bigramme sous forme de paire (chaîne de caractères, fréquence).
     */
    @Override
    public Pair<String, Integer> getGram(int index) {
        return gram.get(index).copy();
    }
}
