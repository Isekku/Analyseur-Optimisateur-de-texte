package layout_evaluation;

public class LayoutEvaluator implements LayoutEvaluatorInterface{

    @Override
    public boolean isTrigram(String s){
        return s.length() == 3;
    }


    @Override
    public boolean isCapsLetter(char c) {
        return c>=65 && c<=90;
    }

    public boolean isToBigForLayout(String s, KeyboardLayout layout){
        if(isTrigram(s)){
            for(char c : s.toCharArray()){
                if(isCapsLetter(c)){
                    return true;
                }else if(layout.getLayout().get(c).)

            }
        }
    }

    

    
}