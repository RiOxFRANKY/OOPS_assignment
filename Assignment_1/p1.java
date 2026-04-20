import java.util.Scanner;

public class p1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        short a = sc.nextShort();
        short b = sc.nextShort();
        
        int sumInt = a + b;
        short sumShort = (short)(a + b);
        
        System.out.println(sumInt);
        System.out.println(sumShort);
        
        sc.close();
    }
}
