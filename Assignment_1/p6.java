import java.util.Scanner;

class Pizza {
    public void order(String size, String... toppings) {
        System.out.println(size);
        for (int i = 0; i < toppings.length; i++) {
            System.out.println(toppings[i]);
        }
    }
}

public class p6 {
    public static void main(String[] args) {
        if (args.length > 0) {
            String size = args[0];
            System.out.println(size);
            for (int i = 1; i < args.length; i++) {
                System.out.println(args[i]);
            }
        } else {
            Scanner sc = new Scanner(System.in);
            String size = sc.next();
            String remaining = sc.nextLine().trim();
            String[] toppings = remaining.isEmpty() ? new String[0] : remaining.split(" ");
            
            Pizza p = new Pizza();
            p.order(size, toppings);
            
            sc.close();
        }
    }
}
