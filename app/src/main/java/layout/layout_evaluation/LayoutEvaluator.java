package layout.layout_evaluation;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import Analyseur.ngram.BiGram;
import Analyseur.ngram.Ngram;
import Analyseur.ngram.UniGram;
import layout.KeyboardLayout;
import utils.Pair;
import layout.KeyboardLayout.Finger;


class LayoutEvaluator implements LayoutEvaluatorInterface{

    protected final KeyboardLayout keyboardLayout;

    public LayoutEvaluator(KeyboardLayout keyboardLayout) {
        this.keyboardLayout = keyboardLayout;
    }

    public boolean isLSB(Position first,String firstname, Position second, String secondname){
        if(firstname.equals("maj")||firstname.equals("opt")){
            return keyboardLayout.findKey(secondname.charAt(0)).getFinger().equals(Finger.LITTLE)
            && first.isSameHand(5,second)  
            && first.y != second.y && first.x == second.x;
        }
        else{
            return keyboardLayout.findKey(firstname.charAt(0)).getFinger().equals(keyboardLayout.findKey(secondname.charAt(0)).getFinger()) 
            && first.isSameHand(5,second)  
            && first.y != second.y && first.x == second.x;
        }
    }
    public boolean isScissors(Position first, Position second){
        return first.x == second.x && first.y != second.y;
    }
    public boolean isHandAlternation(Position first,String firstname, Position second, String secondname){
        return !first.isSameHand(5,second);
    }
    public boolean isInwardRoll(Position first,String firstname, Position second, String secondname){
        if(first.isSameHand(5, second)){
            if(isLSB(first, firstname, second, secondname)||isScissors(first, second)){
                return false;
            }else{
                if(firstname.equals("maj")||firstname.equals("opt")){
                    return !(keyboardLayout.findKey(secondname.charAt(0)).getFinger().equals(Finger.LITTLE)) 
                    && first.y > second.y;
                }else{
                return !(keyboardLayout.findKey(firstname.charAt(0)).getFinger().equals(keyboardLayout.findKey(secondname.charAt(0)).getFinger()))
                && first.y > second.y;
                }
            }
        }return false;
    }
    public boolean isOutwardRoll(Position first,String firstname, Position second, String secondname){
        if(first.isSameHand(5, second)){
            if(isLSB(first, firstname, second, secondname)||isScissors(first, second)){
                return false;
            }else{
                if(firstname.equals("maj")||firstname.equals("opt")){
                    return !(keyboardLayout.findKey(secondname.charAt(0)).getFinger().equals(Finger.LITTLE)) 
                    && first.y < second.y;
                }else{
                return !(keyboardLayout.findKey(firstname.charAt(0)).getFinger().equals(keyboardLayout.findKey(secondname.charAt(0)).getFinger()))
                && first.y < second.y;
                }
            }
        }return false;
    }
    public boolean isBadRedirect(Position first,String firstname, Position second, String secondname,Position third,String thirdname){
        String[] l = {firstname, secondname,thirdname};
        boolean index = false;
        for(String name : l){
            if(!(name.equals("maj")||name.equals("opt"))){
                if(keyboardLayout.findKey(name.charAt(0)).getFinger().equals(Finger.INDEX)){
                    index = true;
                    break;
                }
            }
        }
        
        return first.x == second.x && first.y == second.y &&
        first.isSameHand(5, second) && second.isSameHand(5, third)&&
        first.y > second.y && second.y > third.y && !index;
        
    }

    public boolean isRedirect(Position first, String firstname, Position second, String secondname, Position third, String thirdname){
        String[] l = {firstname, secondname,thirdname};
        boolean index = false;
        for(String name : l){
            if(!(name.equals("maj")||name.equals("opt"))){
                if(keyboardLayout.findKey(name.charAt(0)).getFinger().equals(Finger.INDEX)){
                    index = true;
                    break;
                }
            }
        }
        
        return first.x == second.x && first.y == second.y &&
        first.isSameHand(5, second) && second.isSameHand(5, third)&&
        first.y > second.y && second.y > third.y && index;
    }

    public boolean isSFB(Position first,String firstname, Position second, String secondname) {
        if(first.isSameHand(5, second)){
            if(firstname.equals("maj")||firstname.equals("opt")){
                return (keyboardLayout.findKey(secondname.charAt(0)).getFinger().equals(Finger.LITTLE));
            }else return (keyboardLayout.findKey(firstname.charAt(0)).getFinger().equals(keyboardLayout.findKey(secondname.charAt(0)).getFinger()));
        }else return false;
    }

    public boolean isSFK(Position first,Position second,Position third){
        return first.isSameHand(5,second) && !(first.isSameHand(5,third));
    }

    @Override
    public double uniGramIteration(Pair<String, Integer> gram){
        return 1;
    }
        
    
    


  


    @Override
    public Pair<MovementType, Double> getMovementWeights() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getMovementWeights'");
    }

    @Override
    public void setWeight(MovementType type, double weight) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setWeight'");
    }


    @Override
    public double calculateHandBalance(Pair<String, Integer> nGrams, KeyboardLayout layout) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'calculateHandBalance'");
    }

    @Override
    public List<Pair<MovementType, Double>> biGramIteration(Pair<String, Integer> gram) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'biGramIteration'");
    }

    @Override
    public List<Pair<MovementType, Double>> triGramIteration(Pair<String, Integer> gram) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'triGramIteration'");
    }

    
}