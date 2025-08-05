package OOPSpracical;

public class AreaCircle2 {
    void calculateArea(double radius) {
        double area = 3.14159 * radius * radius;
        System.out.println("Radius: " + radius);
        System.out.println("Area of the circle: " + area);
    }

    public static void main(String[] args) {
        AreaCircle2 c = new AreaCircle2(); 
        c.calculateArea(2.5); 
    }
}
