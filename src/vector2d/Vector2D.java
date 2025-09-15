package vector2d;

public class Vector2D {
    private double dx ;
    private double dy ;

    public Vector2D(double dx , double dy){
        this.dx = dx;
        this.dy = dy;
    }

    public double getDx(){
        return dx;
    }

    public double getDy() {
        return dy;
    }

    public void setDx(double dx) {
        this.dx = dx;
    }

    public void setDy(double dy) {
        this.dy = dy;
    }

    public Vector2D add(Vector2D other){
        double newX = this.dx + other.dx;
        double newY = this.dy + other.dy;
        return new Vector2D(newX , newY);
    }

    public Vector2D sub(Vector2D other){
        double newX = this.dx - other.dx;
        double newY = this.dy - other.dy;
        return new Vector2D(newX, newY);
    }

    public Vector2D mul(double scalar){
        double newX = this.dx * scalar;
        double newY = this.dy * scalar;
        return new Vector2D(newX, newY);
    }

    public double dotProduct(Vector2D other){

        return this.dx * other.dx + this.dy * other.dy;

    }

    public double crossProduct(Vector2D other){

        return this.dx * other.dy - this.dy * other.dx;

    }

    public double magnitude(){
        return Math.sqrt(dx*dx + dy*dy);
    }

    public Vector2D normalize(){        //unit vector (length => 1)
        double mag = magnitude();
        if(mag==0){
            return new Vector2D(0 , 0);
        }else{
            return new Vector2D(this.dx/mag , this.dy/mag);
        }
    }

    @Override
    public String toString() {
        return "("+ String.format("%.2f" , getDx() ) + " , " + String.format("%.2f" , getDy() )+ ")";
    }
}
