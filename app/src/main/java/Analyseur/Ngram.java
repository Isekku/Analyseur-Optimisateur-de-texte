package Analyseur;

import layout.Key;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;


import layout.KeyboardLayout;
import utils.Pair;

public interface Ngram {

    Predicate<Pair<String,Integer>> isNgram();

    default List<Pair<String,Integer>> ngram(List<Pair<String,Integer>> initial) {
        return initial.stream()
            .filter(isNgram())    
            .collect(Collectors.toList());
    }
         
}
class UniGram implements Ngram{
    
    KeyboardLayout workingLayout;

    public UniGram (KeyboardLayout workinLayout){
        this.workingLayout = workinLayout;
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
            return (word.length() == 1) && (!workingLayout.findKey(word.charAt(0)).isShift()) &&(!workingLayout.findKey(word.charAt(0)).isShift());
        };
    }
           
}

class BiGram implements Ngram{
    
    KeyboardLayout workingLayout;

    public BiGram (KeyboardLayout workinLayout){
        this.workingLayout = workinLayout;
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
            return count + word.length() == 2;
        };
    }
            
}

class ThreeGram implements Ngram{
    
    KeyboardLayout workingLayout;

    public ThreeGram (KeyboardLayout workinLayout){
        this.workingLayout = workinLayout;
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
            
}


        


