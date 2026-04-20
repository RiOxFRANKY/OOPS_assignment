import java.util.Scanner;

public class p4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String str1 = sc.nextLine();
        String str2 = str1;
        
        System.out.println(str1 == str2);
        System.out.println(str1.equals(str2));
        
        String str3 = sc.nextLine();
        String str4 = sc.nextLine();
        
        System.out.println(str3 == str4);
        System.out.println(str3.equals(str4));
        
        sc.close();
    }
}
