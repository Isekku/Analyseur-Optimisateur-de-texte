package layout.keyboard_layout;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import layout.layout_evaluation.Position;
import utils.Finger;
import utils.Pair;

/**
 * La classe {@code KeyboardLayout} représente la disposition d'un clavier, où chaque touche est
 * associée à une position spécifique et à un ensemble de propriétés comme la nécessité d'utiliser la touche {@code Shift},
 * l'activation d'une touche optionnelle, et le doigt associé pour l'ergonomie.
 * Elle permet de gérer la configuration d'un clavier, d'ajouter des touches et de les organiser selon les lignes et les positions.
 */
public class KeyboardLayout implements KeyboardLayoutInterface {

    /** Carte qui associe chaque caractère à une touche et à sa position. */
    protected ConcurrentHashMap<Character, Pair<Key, Position>> layout;

    /** Position de la touche optionnelle (comme Ctrl ou Option). */
    final protected Position option;

    /** Position de la touche Shift. */
    final protected Position shift;

    /**
     * Retourne la position de la touche Shift.
     * 
     * @return La position de la touche Shift.
     */
    public Position getShift(){
        return shift;
    }

    /**
     * Retourne la position de la touche optionnelle.
     * 
     * @return La position de la touche optionnelle.
     */
    public Position getOption(){
        return option;
    }

    /**
     * Constructeur pour initialiser la disposition du clavier.
     * 
     * @param shift La position de la touche Shift.
     * @param option La position de la touche optionnelle.
     */
    public KeyboardLayout(Position shift, Position option) {
        layout = new ConcurrentHashMap<>();
        this.shift = shift;
        this.option = option;
    }

    /**
     * Retourne une copie de la disposition du clavier sous forme de carte.
     * 
     * @return Une copie de la disposition du clavier.
     */
    @Override
    public HashMap<Character, Pair<Key, Position>> getLayout() {
        return new HashMap<>(layout);
    }

    /**
     * Retourne la position associée à une touche spécifiée.
     * 
     * @param keyName Le nom de la touche (caractère).
     * @return La position de la touche dans la disposition.
     */
    @Override
    public Position getPosition(char keyName) {
        return layout.get(keyName).getValue();
    }

    /**
     * Ajoute une touche à la disposition du clavier à une position donnée.
     * Si la touche existe déjà ou si la position est déjà occupée, une exception est lancée.
     * 
     * @param name Le caractère de la touche.
     * @param shift Indique si la touche nécessite la touche {@code Shift}.
     * @param optional Indique si la touche est optionnelle.
     * @param position La position de la touche sur le clavier.
     * @param finger Le doigt associé à la touche.
     * @param rest Indique si la touche est une touche de repos.
     * @throws Exception Si la touche existe déjà ou si la position est déjà occupée.
     */
    @Override
    public void addKey(Character name, boolean shift, boolean optional, Position position, Finger finger, boolean rest) throws Exception {
        if (layout.containsKey(name)) {
            System.err.println("Existe déjà:" + name);
        }

        for (Map.Entry<Character, Pair<Key, Position>> entry : layout.entrySet()) {
            if (entry.getValue().getValue().equals(position)) {
                Key existingKey = entry.getValue().getKey();
                if (existingKey.shift == shift && existingKey.optional == optional) {
                    System.out.println("Probleme");
                    throw new Exception("La position est déjà occupée par une touche avec le même shift et la même activation par touche option.");
                }
            }
        }
        layout.put(name, new Pair<>(new Key(shift, name, optional, finger, rest), position));
    }

    /**
     * Recherche la position de repos pour un doigt donné basé sur la position spécifiée.
     * 
     * @param position La position actuelle de la touche.
     * @return La position de repos pour le doigt correspondant.
     * @throws IllegalArgumentException Si aucune position de repos n'est trouvée pour ce doigt.
     */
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

    /**
     * Recherche et retourne la touche associée à un caractère donné dans la disposition.
     * 
     * @param name Le caractère de la touche à rechercher.
     * @return La touche associée à ce caractère, ou {@code null} si la touche n'existe pas.
     */
    @Override
    public Key findKey(char name) {
        if (!layout.containsKey(name)) {
            //System.out.println("Ne contient pas : " + "\"" + name + "\"");
            return null;
        }

        Pair<Key, Position> pair = layout.get(name);
        if (pair == null) {
            System.err.println("La clé '" + name + "' n'existe pas dans la disposition.");
            return null;
        }
        return pair.getKey();
    }

    /**
     * Ajoute une rangée de touches à la disposition du clavier. Chaque rangée comprend une ligne de touches normales,
     * une ligne de touches Shift, une ligne de touches optionnelles et une ligne de touches Shift optionnelles.
     * 
     * @param finger La chaîne représentant les doigts associés aux touches de cette rangée.
     * @param row La ligne de touches normales.
     * @param shiftRow La ligne de touches Shift.
     * @param optionRow La ligne de touches optionnelles.
     * @param shiftOptionRow La ligne de touches Shift optionnelles.
     * @param numberRow Le numéro de la rangée.
     * @throws Exception Si les lignes ne sont pas de la même taille ou si une touche ne peut pas être ajoutée.
     */
    @Override
    public void addRow(String finger, String row, String shiftRow, String optionRow, String shiftOptionRow, int numberRow) throws Exception {
        if (row.length() != shiftRow.length() || row.length() != optionRow.length() || row.length() != shiftOptionRow.length() || row.length() != finger.length()) {
            System.out.println(numberRow + ": " + row.length() + "; " + shiftRow.length() + "; " + finger.length() + "; " + optionRow.length() + "; " + shiftOptionRow.length());
            throw new Exception("Les 6 rangées à préciser doivent être de même taille");
        }

        for (int i = 0; i < row.length(); i++) {
            addKey(row.charAt(i), false, false, new Position(numberRow, i), Finger.getFinger(finger.charAt(i)), Finger.isRest(finger.charAt(i)));
            addKey(shiftRow.charAt(i), true, false, new Position(numberRow, i), Finger.getFinger(finger.charAt(i)), Finger.isRest(finger.charAt(i)));
            if (row.charAt(i) != '.') {
                addKey(optionRow.charAt(i), false, true, new Position(numberRow, i), Finger.getFinger(finger.charAt(i)), Finger.isRest(finger.charAt(i)));
                addKey(shiftOptionRow.charAt(i), true, true, new Position(numberRow, i), Finger.getFinger(finger.charAt(i)), Finger.isRest(finger.charAt(i)));
            }
        }
    }

    /**
     * Initialise une disposition AZERTY pour un clavier Mac.
     * Cette méthode ajoute des touches spécifiques à la disposition AZERTY de type Mac.
     * 
     * @throws Exception Si l'ajout d'une touche échoue.
     */
    public void initializeAZERTYforMac() throws Exception {
        addRow("5543222234555", "@&é\"'(§è!çà)-", "#1234567890°_", "•ë“‘{¶«¡Çø}—", "Ÿ´„”’[å»ÛÁØ]–", 0);
        addRow("543222234555", "azertyuiop^$", "AZERTYUIOP¨*", "æÂê®†Úºîœπô€", "ÆÅÊ‚™.ªïŒ∏Ô¥", 1);
        addRow("543222234555", "qsdfghjklmù`", "QSDFGHJKLM%£", "‡Ò∂ƒﬁÌÏÈ¬µÙ.", "Ω∑∆·ﬂÎÍË|Ó‰.", 2);
        addRow("54322222345", "<wxcvbn,;:=", ">WXCVBN?./+", "≤‹≈©◊ß~∞…÷≠", "≥›⁄¢√∫ı¿•\\±", 3);
        addKey(' ', false, false, new Position(4, 4), Finger.THUMB, false);
    }
}
