package Analyseur;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

import utils.Pair;

/**
 * La classe CorpusAnalyser permet d'analyser un corpus de texte en comptant les occurrences de chaque mot
 * ou chaîne de caractères, tout en filtrant certains éléments indésirables, et en fournissant des méthodes
 * pour récupérer et afficher les résultats.
 * <p>
 * Cette classe utilise un {@link ConcurrentHashMap} pour stocker les occurrences de mots et permet de filtrer,
 * trier et afficher les résultats.
 * </p>
 */
public class CorpusAnalyser implements CorpusAnalyserInterface {
    
    /** Le nom du corpus. */
    public final String name;

    /**Permet d'optenir le nom de du corpus */
    @Override
    public String getName(){return name;}

    /** La map concurrente qui contient les occurrences des mots ou chaînes. */
    public final ConcurrentHashMap<String, Integer> occurences;

    /**
     * Constructeur de la classe CorpusAnalyser.
     * 
     * @param name Le nom du corpus à analyser.
     */
    public CorpusAnalyser(String name) {
        this.name = name;
        occurences = new ConcurrentHashMap<>();
    }

    /**
     * Ajoute une occurrence pour un mot ou une chaîne donnée. Si le mot existe déjà,
     * sa fréquence est incrémentée.
     * 
     * @param a Le mot ou la chaîne dont l'occurrence doit être ajoutée.
     */
    @Override
    public void addOccurence(String a) {
        occurences.merge(a, 1, Integer::sum);
    }

    /**
     * Vérifie si un mot ou une chaîne est "maléfique", c'est-à-dire si elle contient 
     * plus d'une lettre majuscule, ou si elle est une chaîne trop courte contenant 
     * uniquement une seule lettre majuscule.
     * 
     * @param s La chaîne à vérifier.
     * @return true si la chaîne est valide, false si elle contient trop de majuscules
     *         ou est trop courte.
     */
    private boolean notEvilGrams(String s) {
        String[] caps = {
            "A", "B", "C", "D", "E", "F", "G", "H", 
            "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", 
            "S", "T", "U", "V", "W", "X", "Y", "Z"
        };
        int contain = 0;
        for (String a : caps) {
            if (s.contains(a)) contain++;
        }
        return (contain == 0) || (contain == 1 && s.length() <= 2);
    }

    /**
     * Retourne une liste filtrée des paires de mots (ou chaînes) et de leurs fréquences,
     * en excluant ceux qui apparaissent moins d'une fois, les espaces, et les mots malveillants.
     * Les résultats sont triés par fréquence décroissante.
     * 
     * @return La liste des paires (mot, fréquence) filtrée et triée.
     */
    @Override
    public List<Pair<String, Integer>> filteredList() {
        CopyOnWriteArrayList<Pair<String, Integer>> l = new CopyOnWriteArrayList<>();
        occurences.forEach((x, y) -> l.add(new Pair<>(x, y)));
        List<Pair<String, Integer>> l2 = l.stream()
            .filter(x -> x.getValue() > 1)
            .filter(x -> !x.getKey().equals(" "))
            .filter(x -> notEvilGrams(x.getKey()))
            .sorted((x, y) -> Integer.compare(y.getValue(), x.getValue()))
            .collect(Collectors.toList());
        return l2;
    }

    /**
     * Affiche le nom du corpus suivi des paires de mots (ou chaînes) et de leurs fréquences,
     * triées par fréquence décroissante.
     */
    @Override
    public void print() {
        List<Pair<String, Integer>> l = filteredList();
        l.sort((p1, p2) -> Integer.compare(p2.getValue(), p1.getValue()));
        System.out.println(name);
        l.forEach(System.out::println);
        System.out.println();
    }

    /**
     * Enregistre les résultats de l'analyse sous forme de fichier CSV.
     * Le fichier CSV contiendra les n-grams (ou autres éléments de type String) ainsi que leurs occurrences.
     * Le nom du fichier est dérivé du nom de l'objet et se termine par "_analyse.csv".
     * 
     * Exemple de structure du fichier CSV :
     * <pre>
     * Ngram,Occurrences
     * ngram_1,10
     * ngram_2,5
     * </pre>
     * 
     * Si une erreur se produit lors de la création ou de l'écriture du fichier CSV, 
     * un message d'erreur est affiché dans la sortie d'erreur.
     * 
     * @throws IOException Si une erreur se produit lors de l'écriture dans le fichier.
     */
    @Override
    public void saveToCSV() {
        String lastElement = Paths.get(name).getFileName().toString();
        String csvFileName = "src/main/resources/OUT/" + lastElement + "_analyse.csv";
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(csvFileName))) {
            writer.write("Ngram,Occurrences\n");
            for (Pair<String, Integer> entry : filteredList()) {
                writer.write(entry.getKey() + "," + entry.getValue() + "\n");
            }
            //System.out.println("Résultats enregistrés dans " + csvFileName);
        } catch (IOException e) {
            System.err.println("Erreur lors de l'enregistrement du fichier CSV : " + e.getMessage());
        }
    }
}
