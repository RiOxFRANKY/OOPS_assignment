import java.util.Scanner;

class Circle {
    public static final double PI = 3.14;
    public double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public Circle(Circle c) {
        this.radius = c.radius;
    }

    public double getArea() {
        return PI * radius * radius;
    }
}

public class p2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double r = sc.nextDouble();

        Circle c1 = new Circle(r);
        System.out.println(c1.getArea());

        Circle c2 = c1; 
        Circle c3 = new Circle(c1);

        c1.radius = sc.nextDouble();

        System.out.println(c1.getArea());
        System.out.println(c2.getArea());
        System.out.println(c3.getArea());

        sc.close();
    }
}
