import java.util.concurrent.ConcurrentHashMap;

public class CompteOccurence {
    

    public final ConcurrentHashMap<Character, Integer> occurences;

    public CompteOccurence(){
        occurences = new ConcurrentHashMap<>();
    }

    public void addOccurence(Character a){
        occurences.merge(a, 1, Integer::sum);
    }

    public void print(){
        occurences.forEach((x,y) -> System.out.println("(" + x + "," + y + ")"));
    }
}
