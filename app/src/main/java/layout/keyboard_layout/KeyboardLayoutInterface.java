package layout.keyboard_layout;

import java.util.HashMap;

import layout.layout_evaluation.Position;
import utils.Finger;
import utils.Pair;

public interface KeyboardLayoutInterface {

    public HashMap<Character, Pair<Key,Position>> getLayout();
    public Position getPosition(char keyName);
    public Key findKey(char name);
    public void addKey(Character name , boolean shift,boolean optional, Position position, Finger finger,boolean rest) throws Exception;
    public void addRow (String finger,String row, String shiftRow, String optionRow, String shiftOptionRow, int numberRow) throws Exception;

}
