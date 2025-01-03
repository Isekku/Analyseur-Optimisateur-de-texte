package layout_evaluation;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class KeyboardLayout {

    private ConcurrentHashMap<Character,Pair<Key,Position>> layout;

    // Constructeur pour initialiser la map
    public KeyboardLayout() {
        layout = new ConcurrentHashMap<Character,Pair<Key,Position>>();
    }

    // Méthode pour obtenir une copie de la map
    public ConcurrentHashMap<Key, Position> getLayout() {
        return new ConcurrentHashMap<Key, Position>(layout);
    }


    public void addKey(Character name , Position position) throws Exception {
        if (layout.containsKey(name)) {
            throw new Exception("La clé existe déjà dans la disposition.");
        }
        layout.compute(name, (k, v) -> {
            for (Map.Entry<Key, Position> entry : layout.entrySet()) {
                if (entry.getValue().equals(position)) {
                    if (entry.getKey().shift != key.shift) {
                        return position;
                    } else {
                        throw new IllegalStateException("La position est déjà occupée par une clé avec le même shift.");
                    }
                }
            }
            return position;
        });
    }

}
