package Analyseur.ngram;

import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import utils.Pair;

/**
 * L'interface Ngram définit les méthodes nécessaires pour manipuler des n-grammes
 * dans le cadre d'une analyse de texte, où chaque n-gramme est représenté par une
 * paire de chaîne de caractères et de fréquence associée.
 * <p>
 * Un n-gramme peut être un unigramme, bigramme, trigramme, ou tout autre type de séquence
 * de caractères. Cette interface permet de valider un n-gramme, d'obtenir un n-gramme spécifique
 * à partir d'un index et de récupérer tous les n-grammes valides présents dans une liste.
 * </p>
 * <p>
 * Cette interface est une interface scellée, permettant uniquement aux classes UniGram, 
 * BiGram et ThreeGram de l'implémenter.
 * </p>
 */
public sealed interface Ngram permits UniGram, BiGram, ThreeGram {

    /**
     * Définit un prédicat qui permet de valider si une paire (représentant un n-gramme)
     * est un n-gramme valide selon un certain critère.
     * 
     * @return Un prédicat qui détermine si une paire (n-gramme) est valide ou non.
     */
    Predicate<Pair<String, Integer>> isNgram();

    /**
     * Retourne un n-gramme (pair de chaîne de caractères et de fréquence) à un index
     * spécifique dans la collection.
     * 
     * @param index L'index du n-gramme à récupérer.
     * @return Le n-gramme sous forme d'une paire (chaîne de caractères, fréquence).
     */
    Pair<String, Integer> getGram(int index);

    /**
     * Retourne la liste complète des n-grammes (paires de chaîne de caractères et fréquences).
     * 
     * @return La liste des n-grammes sous forme de paires (chaîne de caractères, fréquence).
     */
    List<Pair<String, Integer>> getNgram();

    /**
     * Filtre une liste initiale de paires (n-grammes) et retourne seulement les n-grammes
     * valides selon le prédicat défini dans {@link #isNgram()}. Les n-grammes invalides
     * sont exclus de la liste retournée.
     * 
     * @param initial La liste initiale de paires (n-grammes) à filtrer.
     * @return Une nouvelle liste contenant uniquement les n-grammes valides.
     */
    default List<Pair<String, Integer>> ngram(List<Pair<String, Integer>> initial) {
        return initial.stream()
            .filter(isNgram())    
            .collect(Collectors.toList());
    }
}
