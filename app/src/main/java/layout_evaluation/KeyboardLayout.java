package layout_evaluation;
import java.util.concurrent.ConcurrentHashMap;

public class KeyboardLayout {

    protected ConcurrentHashMap<Key,Position> layout ;

    public static KeyboardLayout qwerty(){
        KeyboardLayout layout = new KeyboardLayout();
        layout.layout = new ConcurrentHashMap<Key,Position>();
        layout.layout.put(new Key(false, 'q'), new Position(0,0));
        layout.layout.put(new Key(false, 'w'), new Position(0,1));
        layout.layout.put(new Key(false, 'e'), new Position(0,2));
        layout.layout.put(new Key(false, 'r'), new Position(0,3));
        layout.layout.put(new Key(false, 't'), new Position(0,4));
        layout.layout.put(new Key(false, 'y'), new Position(0,5));
        layout.layout.put(new Key(false, 'u'), new Position(0,6));
        layout.layout.put(new Key(false, 'i'), new Position(0,7));
        
        return layout;
    }

}