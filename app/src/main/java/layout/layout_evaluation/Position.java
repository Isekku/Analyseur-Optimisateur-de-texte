package layout.layout_evaluation;

public class Position {

    protected final double x;
    protected final double y;

    public Position (double x, double y) {
        this.x = x;
        this.y = y;
    }

    @Override 
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Position position = (Position) o;
        return x == position.x && y == position.y;
    }

    public double distance(Position position) {
        return Math.sqrt(Math.pow(x - position.x, 2) + Math.pow(y - position.y, 2));
    }
    

    @Override 
    public int hashCode() {
        return 31 * (int)x + (int)y;
    }

    @Override
    public String toString(){
        return "("+x+","+y+")";
    }

    public boolean isLeftHand(int handPosition) {
        return x < handPosition; 
    }

    public boolean isRightHand(int handPosition) {
        return x >= handPosition; 
    }

    public boolean isSameHand(int handPosition,Position otherHand){
        return isLeftHand(handPosition) && otherHand.isLeftHand(handPosition) 
        || isRightHand(handPosition) && otherHand.isRightHand(handPosition);
    }
}

