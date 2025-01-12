package Analyseur.ngram;

import java.util.List;
import java.util.function.Predicate;

import layout.keyboard_layout.Key;
import layout.keyboard_layout.KeyboardLayoutInterface;
import utils.Pair;

public final class UniGram implements Ngram{
    
    final KeyboardLayoutInterface workingLayout;
    final List<Pair<String,Integer>> gram;

    public UniGram (KeyboardLayoutInterface workinLayout, List<Pair<String,Integer>> ngram){
        this.workingLayout = workinLayout;
        this.gram = ngram(ngram);
    }
    
    @Override
    public Predicate<Pair<String,Integer>> isNgram() {
        return pair -> {
            String word = pair.getKey();
            Key key = workingLayout.findKey(word.charAt(0));
                if (key == null) {
                    System.err.println("Caractère non trouvé dans le layout : " + word.charAt(0));
                    return false;
                }
            return (word.length() == 1) && (!workingLayout.findKey(word.charAt(0)).isShift()) &&(!workingLayout.findKey(word.charAt(0)).isOptional());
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
