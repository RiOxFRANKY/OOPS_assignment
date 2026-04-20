import java.util.Scanner;

public class p3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = i + 1;
        }
        
        int step = 2;
        int skipLimit = 1;
        
        while (skipLimit <= arr.length) {
            int newLen = (arr.length + step - 1) / step;
            int[] temp = new int[newLen];
            int idx = 0;
            
            for (int i = 0; i < arr.length; i += step) {
                temp[idx++] = arr[i];
            }
            arr = temp;
            
            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i]);
                if (i < arr.length - 1) {
                    System.out.print(" ");
                }
            }
            System.out.println();
            
            skipLimit++;
            step++;
        }
        
        sc.close();
    }
}
