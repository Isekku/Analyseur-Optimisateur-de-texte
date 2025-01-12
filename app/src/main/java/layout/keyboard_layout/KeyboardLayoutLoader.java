package layout.keyboard_layout;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import layout.layout_evaluation.Position;
import utils.Finger;

/**
 * La classe <code>KeyboardLayoutLoader</code> fournit une méthode permettant de charger et d'initialiser un clavier à partir d'un fichier JSON.
 * Elle lit les données JSON, valide la structure des rangées, et les ajoute à l'instance de <code>KeyboardLayoutInterface</code> fournie.
 * 
 * <p>Cette classe est utilisée pour lire un fichier de configuration de disposition du clavier et construire un objet représentant cette disposition.</p>
 */
public class KeyboardLayoutLoader {

    /**
     * Initialise un objet <code>KeyboardLayoutInterface</code> à partir d'un fichier JSON contenant les informations sur le clavier.
     * 
     * <p>Le fichier JSON doit suivre un format spécifique, contenant des informations sur les rangées du clavier, les touches et les doigts utilisés.</p>
     * 
     * @param jsonPath Le chemin du fichier JSON contenant la configuration du clavier.
     * @param keyboardLayout L'instance de <code>KeyboardLayoutInterface</code> à initialiser avec les données du fichier JSON.
     * 
     * @return L'instance de <code>KeyboardLayoutInterface</code> initialisée avec les données du fichier JSON.
     * 
     * @throws IOException Si une erreur survient lors de la lecture du fichier JSON.
     * @throws Exception Si le fichier JSON ne respecte pas le format attendu, ou si des données manquent (comme les rangées ou les doigts).
     */
    public static KeyboardLayoutInterface initializeFromJSON(String jsonPath, KeyboardLayoutInterface keyboardLayout) throws IOException, Exception {
        // Création d'un objet ObjectMapper pour manipuler le fichier JSON
        ObjectMapper mapper = new ObjectMapper();
        
        // Lecture du fichier JSON
        JsonNode rootNode = mapper.readTree(new File(jsonPath));

        // Vérification de la présence du tableau 'rows' dans le JSON
        if (!rootNode.has("rows")) {
            throw new Exception("Le JSON doit contenir un tableau 'rows'");
        }

        JsonNode rowsNode = rootNode.get("rows");

        // Itération sur les rangées du clavier définies dans le JSON
        for (JsonNode rowNode : rowsNode) {
            // Vérification que toutes les propriétés nécessaires sont présentes pour chaque rangée
            if (!rowNode.has("row") || !rowNode.has("shiftRow") || !rowNode.has("optionRow") || !rowNode.has("shiftOptionRow") || !rowNode.has("numberRow")) {
                throw new Exception("Chaque rangée doit contenir 'row', 'shiftRow', 'optionRow', 'shiftOptionRow' et 'numberRow'");
            }

            // Extraction des informations de chaque rangée
            String row = rowNode.get("row").asText();
            String shiftRow = rowNode.get("shiftRow").asText();
            String optionRow = rowNode.get("optionRow").asText();
            String shiftOptionRow = rowNode.get("shiftOptionRow").asText();
            int numberRow = rowNode.get("numberRow").asInt();

            // Vérification de la présence des informations sur les doigts
            if (!rowNode.has("fingers")) {
                throw new Exception("Chaque rangée doit contenir 'fingers'");
            }
            String fingers = rowNode.get("fingers").asText();

            // Ajout des rangées au clavier
            keyboardLayout.addRow(fingers, row, shiftRow, optionRow, shiftOptionRow, numberRow);
        }

        // Ajout de la barre d'espace (associée au pouce)
        keyboardLayout.addKey(' ', false, false, new Position(4, 4), Finger.THUMB, false);

        return keyboardLayout;
    }
}
