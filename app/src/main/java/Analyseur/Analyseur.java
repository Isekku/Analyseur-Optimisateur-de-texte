package Analyseur;

import java.io.BufferedReader;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.LinkedList;
import java.util.List;

public class Analyseur {

    public static void main(String[] args) {
        Path repertoire = Paths.get("src/main/resources");
        List<Path> listeCorpus = new LinkedList<>();
        List<CorpusAnalyserInterface> listeAnalyseurs = new LinkedList<>();

        try (DirectoryStream<Path> fichiers = Files.newDirectoryStream(repertoire)) {
            for (Path fichier : fichiers) {
                if (Files.isRegularFile(fichier)) listeCorpus.add(fichier);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        Path currentPath;
        for (Path chemin : listeCorpus) {
            currentPath = chemin;
            CorpusAnalyserInterface compte = new CorpusAnalyser(chemin.toString()); // Utilisation de l'interface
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
                listeAnalyseurs.add(compte);
            } catch (Exception e) {
                System.err.println("Fichier invalide : " + currentPath);
            }
        }

        for (CorpusAnalyserInterface e : listeAnalyseurs) e.print(); // Appel de print via l'interface
    }
}