package layout.layout_evaluation;

import utils.Pair;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import layout.KeyboardLayout;

public class LayoutEvaluator implements LayoutEvaluatorInterface{


    private final Map<MovementType, Double> movementsWeights;
    private final Map<MovementType,Integer> movementsCount;

    public LayoutEvaluator() {
        movementsWeights = new HashMap<>();
        movementsCount = new HashMap<>();

    }

    @Override
    public boolean isTrigram(String s,KeyboardLayout layout){
        return realSize(s,layout) == 3;
    }

    @Override
    public boolean isBigram(String s,KeyboardLayout layout){
        return s.length() == 2;
    }


    @Override
    public boolean isCapsLetter(char c) {
        return c>=65 && c<=90;
    }

    @Override
    public double evaluate(List<Pair<String, Integer>> corpusList,KeyboardLayout layout) {
        return 0;
    }


    @Override
    public Map<MovementType, Double> getMovementWeights() {
        return new HashMap<>(movementsWeights);
    }

    @Override
    public void setWeight(MovementType type, double weight) {
        movementsWeights.put(type, weight);
        movementsCount.put(type,0);
    }

    @Override
    public Map<MovementType, Integer> getMovementCounts() {
        return new HashMap<>(movementsCount);
    }

    @Override
    public int realSize(String s, KeyboardLayout layout){
        int length = s.length();

        for(char c : s.toCharArray()){
            if(isCapsLetter(c)){
                length ++;
            }else if(layout.getLayout().get(c).getKey().isShift()){
                length ++;
            }
        }
        return length;
        }


    @Override
    public boolean isToBigForLayout(String s, KeyboardLayout layout){
        return realSize(s,layout) > 3;
    }



    
}