package Analyseur;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

import Analyseur.utils.Pair;

public class CorpusAnalyser implements CorpusAnalyserInterface{
    
    public final String name;
    public final ConcurrentHashMap<String, Integer> occurences;

    public CorpusAnalyser(String name){
        this.name = name;
        occurences = new ConcurrentHashMap<>();
    }

    @Override
    public void addOccurence(String a){
        occurences.merge(a, 1, Integer::sum);
    }

    private boolean notEvilGrams(String s){
        String[] caps = {
            "A", "B", "C", "D", "E", "F", "G", "H", 
            "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", 
            "S", "T", "U", "V", "W", "X", "Y", "Z"
        };
        int contain = 0;
        for(String a : caps){
            if(s.contains(a)) contain++;
        }
        return (contain == 0) || (contain == 1 && s.length() <= 2);
    }

    @Override
    public List<Pair<String, Integer>> filteredList(){
        CopyOnWriteArrayList<Pair<String, Integer>> l = new CopyOnWriteArrayList<>();
        occurences.forEach((x,y) -> l.add(new Pair<>(x, y)));
        List<Pair<String, Integer>> l2 = l.stream()
         .filter(x -> x.getValue() > 1)
         .filter(x -> !x.getKey().equals(" "))
         .filter(x -> notEvilGrams(x.getKey()))
         .sorted((x,y) -> Integer.compare(y.getValue(), x.getValue()))
         .collect(Collectors.toList());
        return l2;
    }

    @Override
    public void print(){
        List<Pair<String, Integer>> l = filteredList();
        l.sort((p1, p2) -> Integer.compare(p2.getValue(), p1.getValue()));
        System.out.println(name);
        l.forEach(System.out::println);
        System.out.println();
    }
}
