package Analyseur.ngram;

import java.util.List;
import java.util.function.Predicate;

import layout.keyboard_layout.Key;
import layout.keyboard_layout.KeyboardLayoutInterface;
import utils.Pair;

public final class ThreeGram implements Ngram{
    
    final KeyboardLayoutInterface workingLayout;
    final List<Pair<String,Integer>> gram;

    public ThreeGram (KeyboardLayoutInterface workinLayout, List<Pair<String,Integer>> ngram){
        this.workingLayout = workinLayout;
        this.gram = ngram(ngram);
    }
    
    @Override
    public Predicate<Pair<String,Integer>> isNgram() {
        return pair -> {
            String word = pair.getKey();
            int count = 0;
            for (char c : word.toCharArray()) {
                Key key = workingLayout.findKey(c);
                if (key == null) {
                    System.out.println("Caractère non trouvé dans le layout : " + c);
                    return false;
                }
            
                if (key.isShift()) count++;
                if (key.isOptional()) count++;
            }
            return count+word.length() == 3;
        };
    }

    @Override
    public List<Pair<String,Integer>> getNgram() {
        return gram;
    }

    @Override
    public Pair<String, Integer> getGram(int index) {
        return gram.get(index).copy();
    }
            
}