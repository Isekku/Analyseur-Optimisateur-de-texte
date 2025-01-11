package layout;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import layout.layout_evaluation.Position;
import utils.Pair;

public class KeyboardLayout {

    private ConcurrentHashMap<Character,Pair<Key,Position>> layout;

    // Constructeur pour initialiser la map
    public KeyboardLayout() {
        layout = new ConcurrentHashMap<Character,Pair<Key,Position>>();
    }

    // Méthode pour obtenir une copie de la map
    public ConcurrentHashMap<Character, Pair<Key,Position>> getLayout() {
        return new ConcurrentHashMap<Character, Pair<Key,Position>>(layout);
    }


    public void addKey(Character name , boolean shift,boolean optional, Position position) throws Exception {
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
        layout.put(name , new Pair<>(new Key(shift,name,optional), position));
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

    public void addRow(String row, String shiftRow, String optionRow, String shiftOptionRow, int numberRow) throws Exception {
        if (row.length() != shiftRow.length() || row.length() != optionRow.length() || row.length() != shiftOptionRow.length()) {
            throw new Exception("Les trois rangées à préciser doivent être de même taille");
        }
    
        for (int i = 0; i < row.length(); i++) {
            addKey(row.charAt(i), false, false, new Position(numberRow, i));
            addKey(shiftRow.charAt(i), true, false, new Position(numberRow, i));
            if (row.charAt(i) != '.') {
                addKey(optionRow.charAt(i), false, true, new Position(numberRow, i));
                addKey(shiftOptionRow.charAt(i), true, true, new Position(numberRow, i));
            }
        }
    }

    public void initializeAZERTYforMac() throws Exception {
        addRow("@&é\"'(§è!çà)-", "#1234567890°_","•ë“‘{¶«¡Çø}—","Ÿ´„”’[å»ÛÁØ]–", 0);
        addRow("azertyuiop^$", "AZERTYUIOP¨*","æÂê®†Úºîœπô€","ÆÅÊ‚™.ªïŒ∏Ô¥", 1);
        addRow("qsdfghjklmù`", "QSDFGHJKLM%£","‡Ò∂ƒﬁÌÏÈ¬µÙ.","Ω∑∆·ﬂÎÍË|Ó‰.", 2);
        addRow("<wxcvbn,;:=", ">WXCVBN?./+","≤‹≈©◊ß~∞…÷≠","≥›⁄¢√∫ı¿•\\±", 3);
        addKey(' ',false,false,new Position(4,4));
    }


}
