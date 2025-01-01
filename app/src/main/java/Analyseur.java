import java.io.BufferedReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Analyseur {

    public static void main(String[] args) {
        // Charger le corpus depuis un fichier JSON
        Path c1 = Paths.get("src/main/resources/bible.txt");
        Path c2 = Paths.get("src/main/resources/E.coli");
        Path c3 = Paths.get("src/main/resources/world192.txt");
        Path c4 = Paths.get("src/main/resources/corpus_bigrams.txt");
        Path c5 = Paths.get("src/main/resources/corpus_long.txt");
        Path c6 = Paths.get("src/main/resources/corpus_medium.txt");
        Path c7 = Paths.get("src/main/resources/corpus_multilingual.txt");
        Path c8 = Paths.get("src/main/resources/corpus_repetitive.txt");
        Path c9 = Paths.get("src/main/resources/corpus_short.txt");
        Path c10 = Paths.get("src/main/resources/corpus_technical.txt");

        Path[] chemins = {c1,c2,c3,c4,c5,c6,c7,c8,c9,c10};
    
        
        for (Path chemin : chemins) {
            CompteOccurence compte = new CompteOccurence();
            try (BufferedReader br = Files.newBufferedReader(chemin)) {
                String ligne;
                while ((ligne = br.readLine()) != null) {
                    for (int i = 0; i < ligne.length(); i++) {
                        compte.addOccurence("" + ligne.charAt(i));
                    }
                    for(int i = 0; i < ligne.length() -1; i++){
                        compte.addOccurence("" + ligne.charAt(i) + ligne.charAt(i+1));
                    }
                    for(int i = 0; i < ligne.length() - 2; i++){
                        compte.addOccurence("" + ligne.charAt(i) + ligne.charAt(i+1) + ligne.charAt(i+2));
                    }
                }
            }catch (Exception e) {
                e.printStackTrace();
            }
            System.out.println(chemin.toString());
            compte.print();
        }
        // Afficher les résultats
        //compte.print();
    }
}