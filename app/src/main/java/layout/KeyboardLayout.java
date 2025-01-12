package layout;

import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import layout.layout_evaluation.Position;
import utils.Pair;

public class KeyboardLayout {

    protected ConcurrentHashMap<Character,Pair<Key,Position>> layout;
    final protected Position option;
    final protected Position shift;

    public Position getShift(){
        return shift;
    }

    public Position getOption(){
        return option;
    }

    public enum Finger {
        INDEX,
        MIDDLE,
        RING,
        LITTLE,
        THUMB;

        public static Finger getFinger(char s) {
            switch (s) {
                case '1','A':
                    return THUMB;
                case '2','B':
                    return INDEX;
                case '3','C':
                    return MIDDLE;
                case '4','D':
                    return RING;
                case '5','E':
                    return LITTLE;
                default:
                    throw new IllegalArgumentException("Invalid finger: " + s);
            }
        }


        public static boolean isRest(char s){
            return s >= 65 && s <=69;
        }

    }

    // Constructeur pour initialiser la map
    public KeyboardLayout(Position shift,Position option) {
        layout = new ConcurrentHashMap<Character,Pair<Key,Position>>();
        this.shift = shift;
        this.option = option;
    }

    // Méthode pour obtenir une copie de la map
    public ConcurrentHashMap<Character, Pair<Key,Position>> getLayout() {
        return new ConcurrentHashMap<Character, Pair<Key,Position>>(layout);
    }

    public Position getPosition(char keyName){
        return layout.get(keyName).getValue();
    }

    public void addKey(Character name , boolean shift,boolean optional, Position position,Finger finger,boolean rest) throws Exception {
        if (layout.containsKey(name)) {
            System.err.println("Existe déjà:"+name);
        }

        for (Map.Entry<Character, Pair<Key,Position>> entry : layout.entrySet()) {
            if (entry.getValue().getValue().equals(position)) {
                Key existingKey = entry.getValue().getKey();
                if (existingKey.shift == shift && existingKey.optional == optional) {
                    System.out.println("Probleme");
                    throw new Exception("La position est déjà occupée par une touche avec le même shift et la même activation par touche option.");
                }
            }
        }
        layout.put(name , new Pair<>(new Key(shift,name,optional,finger,rest), position));
    }

    public Position getFingerRest(Position position) {
        for (Map.Entry<Character, Pair<Key, Position>> entry : layout.entrySet()) {
            if (entry.getValue().getValue().equals(position)) {
                Key key = entry.getValue().getKey();
                Finger finger = key.getFinger();
                
                // Chercher la position de repos pour ce doigt
                for (Map.Entry<Character, Pair<Key, Position>> restEntry : layout.entrySet()) {
                    Key restKey = restEntry.getValue().getKey();
                    if (restKey.getFinger() == finger && restKey.isRest()) {
                        return restEntry.getValue().getValue();
                    }
                }
            }
            
        }
        throw new IllegalArgumentException("Aucune position de repos trouvée pour la position : " + position);
    }

    public Key findKey(char name) {
    
        if (!layout.containsKey(name)) {
            System.out.println("Ne contient pas : " + "\""+name+ "\"");
            return null;
        }
        
        Pair<Key, Position> pair = layout.get(name);
        if (pair == null) {
            System.err.println("La clé '" + name + "' n'existe pas dans la disposition.");
            return null; 
        }
        return pair.getKey();
    }

    public void addRow
    (String finger,String row, String shiftRow, String optionRow, String shiftOptionRow, int numberRow) throws Exception {
        if (row.length() != shiftRow.length() || row.length() != optionRow.length() || row.length() != shiftOptionRow.length() ||row.length() != finger.length()) {
            throw new Exception("Les 6 rangées à précisées doivent être de même taille");
        }
    
        for (int i = 0; i < row.length(); i++) {
            addKey(row.charAt(i), false, false, new Position(numberRow, i),Finger.getFinger(finger.charAt(i)),Finger.isRest(finger.charAt(i)));
            addKey(shiftRow.charAt(i), true, false, new Position(numberRow, i),Finger.getFinger(finger.charAt(i)),Finger.isRest(finger.charAt(i)));
            if (row.charAt(i) != '.') {
                addKey(optionRow.charAt(i), false, true, new Position(numberRow, i),Finger.getFinger(finger.charAt(i)),Finger.isRest(finger.charAt(i)));
                addKey(shiftOptionRow.charAt(i), true, true, new Position(numberRow, i),Finger.getFinger(finger.charAt(i)),Finger.isRest(finger.charAt(i)));
            }
        }
    }
    public void initializeAZERTYforMac() throws Exception {
        addRow("5543222234555","@&é\"'(§è!çà)-", "#1234567890°_","•ë“‘{¶«¡Çø}—","Ÿ´„”’[å»ÛÁØ]–", 0);
        addRow("543222234555","azertyuiop^$", "AZERTYUIOP¨*","æÂê®†Úºîœπô€","ÆÅÊ‚™.ªïŒ∏Ô¥", 1);
        addRow("543222234555","qsdfghjklmù`", "QSDFGHJKLM%£","‡Ò∂ƒﬁÌÏÈ¬µÙ.","Ω∑∆·ﬂÎÍË|Ó‰.", 2);
        addRow("54322222345","<wxcvbn,;:=", ">WXCVBN?./+","≤‹≈©◊ß~∞…÷≠","≥›⁄¢√∫ı¿•\\±", 3);
        addKey(' ',false,false,new Position(4,4),Finger.THUMB,false);
    }

    

    /**
     * Initialise le layout à partir d'un fichier JSON
     * @param jsonPath chemin vers le fichier JSON
     * @throws IOException si le fichier ne peut pas être lu
     * @throws Exception si le format du JSON est invalide
     */

     /* 
    public void initializeFromJSON(String jsonPath) throws IOException, Exception {
        System.out.println("\n=== Début de l'initialisation depuis: " + jsonPath + " ===");
        
        ObjectMapper mapper = new ObjectMapper();
        JsonNode rootNode = mapper.readTree(new File(jsonPath));
        System.out.println("JSON chargé avec succès");

        // Vérification que le JSON contient les rows
        if (!rootNode.has("rows")) {
            System.out.println("ERREUR: Le JSON doit contenir un tableau 'rows'");
            throw new Exception("Le JSON doit contenir un tableau 'rows'");
        }

        JsonNode rowsNode = rootNode.get("rows");
        if (!rowsNode.isArray()) {
            System.out.println("ERREUR: 'rows' doit être un tableau");
            throw new Exception("'rows' doit être un tableau");
        }
        
        System.out.println("Nombre de rangées trouvées: " + rowsNode.size());

        // Parcours de chaque rangée
        int rowCount = 0;
        for (JsonNode rowNode : rowsNode) {
            System.out.println("\n--- Traitement de la rangée " + rowCount + " ---");
            
            // Vérification des champs requis
            if (!rowNode.has("row") || !rowNode.has("shiftRow") || 
                !rowNode.has("optionRow") || !rowNode.has("shiftOptionRow") || 
                !rowNode.has("numberRow")) {
                System.out.println("ERREUR: Champs manquants dans la rangée " + rowCount);
                throw new Exception("Chaque rangée doit contenir 'row', 'shiftRow', 'optionRow', 'shiftOptionRow' et 'numberRow'");
            }

            String row = rowNode.get("row").asText();
            String shiftRow = rowNode.get("shiftRow").asText();
            String optionRow = rowNode.get("optionRow").asText();
            String shiftOptionRow = rowNode.get("shiftOptionRow").asText();
            int numberRow = rowNode.get("numberRow").asInt();

            System.out.println("Données de la rangée " + rowCount + ":");
            System.out.println("  row: " + row);
            System.out.println("  shiftRow: " + shiftRow);
            System.out.println("  optionRow: " + optionRow);
            System.out.println("  shiftOptionRow: " + shiftOptionRow);
            System.out.println("  numberRow: " + numberRow);

            try {
                System.out.println("Tentative d'ajout de la rangée " + rowCount);
                addRow(row, shiftRow, optionRow, shiftOptionRow, numberRow);
                System.out.println("Rangée " + rowCount + " ajoutée avec succès");
            } catch (Exception e) {
                System.out.println("ERREUR lors de l'ajout de la rangée " + rowCount + ": " + e.getMessage());
                System.out.println("Stack trace:");
                e.printStackTrace(System.out);
                throw e;
            }
            
            rowCount++;
        }

        // Ajout de la touche espace à une position fixe
        try {
            System.out.println("\n--- Ajout de la touche espace ---");
            addKey(' ', false, false, new Position(4, 4));
            System.out.println("Touche espace ajoutée avec succès");
        } catch (Exception e) {
            System.out.println("ERREUR lors de l'ajout de la touche espace: " + e.getMessage());
            System.out.println("Stack trace:");
            e.printStackTrace(System.out);
            throw e;
        }

        System.out.println("\n=== Initialisation terminée. Nombre total de rangées ajoutées: " + rowCount + " ===");
        
        // Affichage de la taille finale du layout
        System.out.println("Taille finale du layout: " + layout.size() + " touches");
    }
    */
}
