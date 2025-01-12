package Analyseur;

import java.io.BufferedReader;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import Analyseur.ngram.BiGram;
import Analyseur.ngram.ThreeGram;
import Analyseur.ngram.UniGram;
import layout.keyboard_layout.KeyboardLayout;
import layout.keyboard_layout.KeyboardLayoutInterface;
import layout.keyboard_layout.KeyboardLayoutLoader;
import layout.layout_evaluation.LayoutEvaluator;
import layout.layout_evaluation.Position;
import utils.Pair;

public class Analyseur {

    public static void main(String[] args) {
        Path repertoireCorpus = Paths.get("src/main/resources/IN/corpus");
        Path repertoireLayout = Paths.get("src/main/resources/IN/KeyboardLayout");
        List<Path> listeCorpus = new LinkedList<>();
        List<CorpusAnalyserInterface> listeAnalyseurs = new LinkedList<>();

        // Collecte des fichiers dans le répertoire
        try (DirectoryStream<Path> fichiers = Files.newDirectoryStream(repertoireCorpus)) {
            for (Path fichier : fichiers) {
                if (Files.isRegularFile(fichier)) listeCorpus.add(fichier);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Création d'un ExecutorService avec des threads virtuels
        ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor();

        // Soumettre une tâche pour chaque fichier
        for (Path chemin : listeCorpus) {
            executor.submit(() -> {
                CorpusAnalyserInterface compte = new CorpusAnalyser(chemin.toString());
                try (BufferedReader br = Files.newBufferedReader(chemin)) {
                    String ligne;
                    while ((ligne = br.readLine()) != null) {
                        for (int i = 0; i < ligne.length(); i++) {
                            compte.addOccurence("" + ligne.charAt(i));
                        }
                        for (int i = 0; i < ligne.length() - 1; i++) {
                            compte.addOccurence("" + ligne.charAt(i) + ligne.charAt(i + 1));
                        }
                        for (int i = 0; i < ligne.length() - 2; i++) {
                            compte.addOccurence("" + ligne.charAt(i) + ligne.charAt(i + 1) + ligne.charAt(i + 2));
                        }
                    }
                    synchronized (listeAnalyseurs) {
                        listeAnalyseurs.add(compte);
                        compte.saveToCSV();
                    }
                } catch (Exception e) {
                    System.err.println("Fichier invalide : " + chemin);
                }
            });
        }

        // Attendre la fin de toutes les tâches
        executor.shutdown();
        try {
            executor.awaitTermination(Long.MAX_VALUE, java.util.concurrent.TimeUnit.NANOSECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Afficher les résultats
        //for (CorpusAnalyserInterface e : listeAnalyseurs) e.print();
        
        System.out.println("========================");

        

        List<Pair<String, KeyboardLayoutInterface>> layoutList = new LinkedList<>();
        try (DirectoryStream<Path> fichiers = Files.newDirectoryStream(repertoireLayout)) {
            for (Path fichier : fichiers) {
                if (Files.isRegularFile(fichier)){
                    KeyboardLayoutInterface temp = new KeyboardLayout(new Position(3, -1),new Position(4,11));

                    try {
                        temp = KeyboardLayoutLoader.initializeFromJSON(fichier.toString(), temp);
                        layoutList.add(new Pair<>(fichier.toString(), temp));
                    } catch (Exception e) {
                        System.out.println(e);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        //UniGram unGramme = new UniGram(azerty,listeAnalyseurs.get(i).filteredList());
        
        //ThreeGram troisGramme = new ThreeGram(azerty);
        
        // Créer un ExecutorService pour gérer l'exécution parallèle
        ExecutorService executor2 = Executors.newFixedThreadPool(10); // Le nombre de threads dépend de la capacité de ton système

        for (CorpusAnalyserInterface c : listeAnalyseurs) {
            for (Pair<String, KeyboardLayoutInterface> k : layoutList) {
                // Soumettre une tâche à l'exécuteur pour chaque combinaison
                executor2.submit(() -> {

                    // Créer les objets BiGram, ThreeGram et UniGram pour chaque analyseur et chaque clavier
                    BiGram biGramme = new BiGram(k.getValue(), c.filteredList());
                    ThreeGram tgramme = new ThreeGram(k.getValue(), c.filteredList());
                    UniGram uGramme = new UniGram(k.getValue(), c.filteredList());

                    // Créer l'évaluateur et calculer le score final
                    LayoutEvaluator test = new LayoutEvaluator(k.getValue());
                    double finalscore = test.totalEvaluationScore(uGramme, biGramme, tgramme);

                    // Afficher le score pour le corpus actuel
                    System.out.println("Clavier : " + k.getKey() + "\n" + "Score pour corpus " + c.getName() + " : " + finalscore + "\n");
                });
            }
        }

        // Attendre la fin de toutes les tâches
        executor2.shutdown();
        try {
            // Attendre que toutes les tâches se terminent avant de continuer
            executor.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
