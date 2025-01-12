package layout.layout_evaluation;

/**
 * La classe Position représente une position 2D sur un clavier.
 * Elle contient des informations sur les coordonnées de cette position,
 * et fournit des méthodes pour comparer des positions, calculer des distances,
 * et vérifier des relations entre les positions dans le cadre de l'analyse du clavier.
 */
public class Position {

    protected final double x;
    protected final double y;

    /**
     * Constructeur pour initialiser une position avec des coordonnées x et y.
     *
     * @param x La coordonnée x de la position.
     * @param y La coordonnée y de la position.
     */
    public Position(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Redéfinit la méthode equals pour comparer deux objets Position.
     * Deux positions sont considérées égales si elles ont les mêmes coordonnées x et y.
     *
     * @param o L'objet à comparer.
     * @return true si les deux objets sont égaux, sinon false.
     */
    @Override 
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Position position = (Position) o;
        return x == position.x && y == position.y;
    }

    /**
     * Calcule la distance euclidienne entre cette position et une autre position.
     *
     * @param position La position avec laquelle calculer la distance.
     * @return La distance euclidienne entre les deux positions.
     */
    public double distance(Position position) {
        return Math.sqrt(Math.pow(x - position.x, 2) + Math.pow(y - position.y, 2));
    }

    /**
     * Redéfinit la méthode hashCode pour générer un code de hachage basé sur les coordonnées x et y.
     *
     * @return Le code de hachage calculé pour cette position.
     */
    @Override 
    public int hashCode() {
        return 31 * (int)x + (int)y;
    }

    /**
     * Redéfinit la méthode toString pour fournir une représentation sous forme de chaîne de la position.
     *
     * @return La chaîne représentant la position sous la forme "(x, y)".
     */
    @Override
    public String toString(){
        return "("+x+","+y+")";
    }

    /**
     * Détermine si cette position appartient à la main gauche en fonction de la position de la main.
     * 
     * @param handPosition La position de la main (par exemple, la position centrale du clavier).
     * @return true si la position est à gauche de la main, sinon false.
     */
    public boolean isLeftHand(int handPosition) {
        return x < handPosition; 
    }

    /**
     * Détermine si cette position appartient à la main droite en fonction de la position de la main.
     * 
     * @param handPosition La position de la main (par exemple, la position centrale du clavier).
     * @return true si la position est à droite de la main, sinon false.
     */
    public boolean isRightHand(int handPosition) {
        return x >= handPosition; 
    }

    /**
     * Vérifie si cette position et une autre position sont dans la même main.
     * Deux positions sont considérées dans la même main si elles appartiennent toutes les deux à la main gauche ou toutes les deux à la main droite.
     *
     * @param handPosition La position centrale de la main.
     * @param otherHand Une autre position à comparer.
     * @return true si les deux positions sont dans la même main, sinon false.
     */
    public boolean isSameHand(int handPosition, Position otherHand){
        return isLeftHand(handPosition) && otherHand.isLeftHand(handPosition) 
            || isRightHand(handPosition) && otherHand.isRightHand(handPosition);
    }
}
