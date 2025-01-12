package Analyseur;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import Analyseur.ngram.BiGram;
import Analyseur.ngram.ThreeGram;
import Analyseur.ngram.UniGram;
import layout.keyboard_layout.KeyboardLayoutInterface;

class TestProjet {
    private KeyboardLayoutInterface mockLayout;
    private CorpusAnalyser corpusAnalyser;
    
    @BeforeEach
    void setUp() {
        mockLayout = Mockito.mock(KeyboardLayoutInterface.class);
        corpusAnalyser = new CorpusAnalyser("testCorpus");
    }

    @Test
    void testUniGram() {
        corpusAnalyser.addOccurence("a");
        UniGram uGramme = new UniGram(mockLayout, corpusAnalyser.filteredList());
        assertNotNull(uGramme);
    }

    @Test
    void testBiGram() {
        corpusAnalyser.addOccurence("ab");
        BiGram biGramme = new BiGram(mockLayout, corpusAnalyser.filteredList());
        assertNotNull(biGramme);
    }

    @Test
    void testThreeGram() {
        corpusAnalyser.addOccurence("abc");
        ThreeGram tGramme = new ThreeGram(mockLayout, corpusAnalyser.filteredList());
        assertNotNull(tGramme);
    }

    @Test
    void testCorpusAnalyserAddBadOccurrence() {
        corpusAnalyser.addOccurence("hello");
        assertFalse(corpusAnalyser.filteredList().contains("hello"));
    }

    @Test
    void testCorpusAnalyserAddGoodOccurrence() {
        corpusAnalyser.addOccurence("hel");
        assertFalse(corpusAnalyser.filteredList().contains("hel"));
    }

    @Test
    void testCorpusAnalyserEmptyList() {
        assertTrue(corpusAnalyser.filteredList().isEmpty());
    }
 
     // Cas de test sur la gestion des listes d'occurences vides dans les n-grammes
     @Test
     void testUniGramWithEmptyList() {
         UniGram uGramme = new UniGram(mockLayout, corpusAnalyser.filteredList());
         assertNotNull(uGramme, "Le n-gramme uni devrait être initialisé même avec une liste vide.");
     }
 
     @Test
     void testBiGramWithEmptyList() {
         BiGram biGramme = new BiGram(mockLayout, corpusAnalyser.filteredList());
         assertNotNull(biGramme, "Le n-gramme bi devrait être initialisé même avec une liste vide.");
     }
 
     @Test
     void testThreeGramWithEmptyList() {
         ThreeGram tGramme = new ThreeGram(mockLayout, corpusAnalyser.filteredList());
         assertNotNull(tGramme, "Le n-gramme tri devrait être initialisé même avec une liste vide.");
     }
}
