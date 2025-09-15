package Test;
import vector2d.Vector2D;

public class Program {
    public void run(){
        Vector2D v1 = new Vector2D(2.1 , 3.0);
        Vector2D v2 = new Vector2D(3.6 , 5.2);
        System.out.println("ADDITION : " + v1.add(v2));
        System.out.println("SUBTRACTION : " + v1.sub(v2));
        System.out.println("MULTIPLICATION  : " + v1.mul(6));
        System.out.println("DOT PRODUCT : " + String.format("%.2f" , v1.dotProduct(v2)));
        System.out.println("CROSS PRODUCT : " + String.format("%.2f" ,  v1.crossProduct(v2)));
        System.out.println("MAGNITUDE OF V1 : " +  String.format("%.2f" , v1.magnitude()));
        System.out.println("NORMALIZE OF V2 : " + v2.normalize());
        v1.setDx(3);
        v2.setDy(4);
        System.out.println(v1.add(v2));

    }
}
