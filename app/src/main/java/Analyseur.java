import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Analyseur {

    @JsonProperty("corpus") // Spécifie que "corpus" doit être mappé sur la liste d'articles
    private List<Article> corpus;

    // Getter et Setter
    public List<Article> getCorpus() {
        return corpus;
    }

    public void setCorpus(List<Article> corpus) {
        this.corpus = corpus;
    }

    @Override
    public String toString() {
        return "Analyseur{corpus=" + corpus + "}";
    }

    public static void main(String[] args) {
        ObjectMapper objectMapper = new ObjectMapper();
        CompteOccurence compte = new CompteOccurence();

        try {
            // Charger le corpus depuis un fichier JSON
            Analyseur myObject = objectMapper.readValue(new File("src/main/resources/corpus.json"), Analyseur.class);
            List<Article> corpus = myObject.getCorpus();

            // Utilisation d'un ExecutorService pour gérer les threads
            ExecutorService executorService = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());
            CountDownLatch latch = new CountDownLatch(0); // Chaque article sera traité 100 fois

            for (Article article : corpus) {
                // Soumettre les tâches à l'ExecutorService
                    //executorService.submit(() -> {
                        String content = article.getContent();
                        for (int i = 0; i < content.length(); i++) {
                            compte.addOccurence(content.charAt(i));
                        }
                        //latch.countDown(); // Décrémenter le latch lorsque le travail est terminé
                    //});
            }

            // Attendre que toutes les tâches soient terminées
            latch.await();

            // Afficher les résultats
            compte.print();

            // Fermer l'ExecutorService
            executorService.shutdown();
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }
}