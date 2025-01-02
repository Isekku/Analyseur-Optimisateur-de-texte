package Analyseur;

import java.util.List;

import Analyseur.utils.Pair;

public interface CorpusAnalyserInterface {
    void addOccurence(String a);
    List<Pair<String, Integer>> filteredList();
    void print();
}
