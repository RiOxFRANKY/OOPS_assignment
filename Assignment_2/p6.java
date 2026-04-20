import java.util.*;

class Int extends Object {
    int x;

    public Int(int a) {
        x = a;
    }

    @Override
    public String toString() {
        return String.valueOf(x);
    }
}

public class p6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int input = sc.nextInt();
        Int x = new Int(input);
        System.err.println(x);
    }
}
