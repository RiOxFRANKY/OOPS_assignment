import java.util.Scanner;

class Display {
    public void show(int a) {
        System.out.println(a);
    }

    public void show(double a) {
        System.out.println(a);
    }
}

public class p5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        short s = sc.nextShort();
        double d = sc.nextDouble();

        Display obj = new Display();
        obj.show(s);
        obj.show(d);

        sc.close();
    }
}
