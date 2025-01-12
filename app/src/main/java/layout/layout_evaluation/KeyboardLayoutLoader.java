package layout.layout_evaluation;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import layout.KeyboardLayout;
import layout.KeyboardLayout.Finger;

public class KeyboardLayoutLoader {
    public static KeyboardLayout initializeFromJSON(String jsonPath, Position shift, Position option) throws IOException, Exception {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode rootNode = mapper.readTree(new File(jsonPath));

        if (!rootNode.has("rows")) {
            throw new Exception("Le JSON doit contenir un tableau 'rows'");
        }

        KeyboardLayout keyboardLayout = new KeyboardLayout(shift, option);
        JsonNode rowsNode = rootNode.get("rows");

        for (JsonNode rowNode : rowsNode) {
            if (!rowNode.has("row") || !rowNode.has("shiftRow") || !rowNode.has("optionRow") || !rowNode.has("shiftOptionRow") || !rowNode.has("numberRow")) {
                throw new Exception("Chaque rangée doit contenir 'row', 'shiftRow', 'optionRow', 'shiftOptionRow' et 'numberRow'");
            }

            String row = rowNode.get("row").asText();
            String shiftRow = rowNode.get("shiftRow").asText();
            String optionRow = rowNode.get("optionRow").asText();
            String shiftOptionRow = rowNode.get("shiftOptionRow").asText();
            int numberRow = rowNode.get("numberRow").asInt();

            // Doit contenir l'information sur les doigts utilisés
            if (!rowNode.has("fingers")) {
                throw new Exception("Chaque rangée doit contenir 'fingers'");
            }
            String fingers = rowNode.get("fingers").asText();

            keyboardLayout.addRow(fingers, row, shiftRow, optionRow, shiftOptionRow, numberRow);
        }

        keyboardLayout.addKey(' ',false,false,new Position(4,4),Finger.THUMB, false);

        return keyboardLayout;
    }
}
