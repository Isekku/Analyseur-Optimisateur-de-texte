package Analyseur.ngram;

import layout.Key;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;


import layout.KeyboardLayout;
import utils.Pair;

public sealed interface Ngram permits UniGram, BiGram, ThreeGram{

    Predicate<Pair<String,Integer>> isNgram();

    Pair<String,Integer> getGram(int index);

    List<Pair<String,Integer>> getNgram();

    default List<Pair<String,Integer>> ngram(List<Pair<String,Integer>> initial) {
        return initial.stream()
            .filter(isNgram())    
            .collect(Collectors.toList());
    }
         
}






        


