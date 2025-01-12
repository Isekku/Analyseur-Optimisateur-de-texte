package layout.keyboard_layout;

import java.util.HashMap;

import layout.layout_evaluation.Position;
import utils.Finger;
import utils.Pair;

/**
 * L'interface {@code KeyboardLayoutInterface} définit les méthodes nécessaires pour la gestion
 * d'une disposition de clavier. Elle permet d'ajouter des touches, de récupérer la disposition du clavier
 * et de trouver une touche à partir de son caractère.
 */
public interface KeyboardLayoutInterface {

    /**
     * Retourne la position de la touche Shift.
     * 
     * @return La position de la touche Shift.
     */
    public Position getShift();

    /**
     * Retourne la position de la touche optionnelle.
     * 
     * @return La position de la touche optionnelle.
     */
    public Position getOption();

    /**
     * Recherche et retourne la position de repos pour un doigt donné basé sur la position spécifiée.
     * 
     * @param position La position actuelle de la touche.
     * @return La position de repos pour le doigt correspondant.
     * @throws IllegalArgumentException Si aucune position de repos n'est trouvée pour ce doigt.
     */
    public Position getFingerRest(Position position);

    /**
     * Retourne la disposition du clavier sous forme de carte associant chaque caractère
     * à une touche et à sa position.
     * 
     * @return Une carte représentant la disposition du clavier.
     */
    public HashMap<Character, Pair<Key, Position>> getLayout();

    /**
     * Retourne la position associée à une touche donnée par son caractère.
     * 
     * @param keyName Le nom de la touche (caractère).
     * @return La position de la touche dans la disposition.
     */
    public Position getPosition(char keyName);

    /**
     * Recherche et retourne la touche associée à un caractère donné dans la disposition.
     * 
     * @param name Le caractère de la touche à rechercher.
     * @return La touche associée à ce caractère, ou {@code null} si la touche n'existe pas.
     */
    public Key findKey(char name);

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
    public void addKey(Character name, boolean shift, boolean optional, Position position, Finger finger, boolean rest) throws Exception;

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
    public void addRow(String finger, String row, String shiftRow, String optionRow, String shiftOptionRow, int numberRow) throws Exception;
}