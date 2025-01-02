package layout_evaluation;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class KeyboardLayout {

    private ConcurrentHashMap<Key, Position> layout;

    // Constructeur pour initialiser la map
    public KeyboardLayout() {
        layout = new ConcurrentHashMap<Key, Position>();
    }

    // Méthode pour obtenir une copie de la map
    public ConcurrentHashMap<Key, Position> getLayout() {
        return new ConcurrentHashMap<Key, Position>(layout);
    }


    public void addKey(Key key, Position position) throws Exception {
        if (layout.containsKey(key)) {
            throw new Exception("La clé existe déjà dans la disposition.");
        }
        layout.compute(key, (k, v) -> {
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
