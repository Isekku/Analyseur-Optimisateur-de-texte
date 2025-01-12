package Analyseur;

import java.util.List;

import utils.Pair;

/**
 * L'interface CorpusAnalyserInterface définit les méthodes essentielles pour analyser un corpus de texte
 * en comptant les occurrences de mots ou de chaînes, en filtrant les résultats selon certains critères,
 * et en affichant les résultats de manière organisée.
 * <p>
 * Toute classe qui implémente cette interface doit fournir les fonctionnalités suivantes :
 * ajouter des occurrences, filtrer les résultats, et imprimer les informations.
 * </p>
 */
public interface CorpusAnalyserInterface {

    /** Le nom du corpus. */
    String getName();

    /**
     * Ajoute une occurrence pour un mot ou une chaîne donnée. Si le mot existe déjà,
     * sa fréquence est incrémentée.
     * 
     * @param a Le mot ou la chaîne dont l'occurrence doit être ajoutée.
     */
    void addOccurence(String a);

    /**
     * Retourne une liste filtrée des paires de mots (ou chaînes) et de leurs fréquences,
     * en excluant certains éléments indésirables. Les résultats peuvent être triés selon la fréquence ou
     * d'autres critères définis dans l'implémentation.
     * 
     * @return La liste filtrée des paires (mot, fréquence).
     */
    List<Pair<String, Integer>> filteredList();

    /**
     * Affiche le nom du corpus suivi des paires de mots (ou chaînes) et de leurs fréquences,
     * triées par fréquence ou selon d'autres critères définis dans l'implémentation.
     */
    void print();

    void saveToCSV();
}
