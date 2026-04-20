import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

interface Task4 {
    void solve();
}

abstract class Program4 implements Task4 {
    protected Scanner sc;
    
    public Program4(Scanner sc) {
        this.sc = sc;
    }
}

public class P4 extends Program4 {

    public P4(Scanner sc) {
        super(sc);
    }
    
    @Override
    public void solve() {
        System.out.println("n:");
        int n = sc.nextInt();
        
        List<Integer> list = new ArrayList<>();
        System.out.println("scores:");
        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }
        
        List<Integer> scores = new ArrayList<>(list);
        boolean flag = true;
        
        while (flag && !scores.isEmpty()) {
            flag = false;
            long val = 1;
            
            for (int s : scores) {
                val *= s;
                if (val > Integer.MAX_VALUE || val < Integer.MIN_VALUE) {
                    flag = true;
                    break;
                }
            }
            
            if (flag) {
                int maxIdx = 0;
                for (int i = 1; i < scores.size(); i++) {
                    if (scores.get(i) > scores.get(maxIdx)) maxIdx = i;
                }
                scores.remove(maxIdx);
            }
        }
        
        int m = scores.size();
        int[] res = new int[m];
        int[] L = new int[m];
        int[] R = new int[m];
        
        if (m > 0) {
            L[0] = 1;
            for (int i = 1; i < m; i++) L[i] = L[i - 1] * scores.get(i - 1);
            
            R[m - 1] = 1;
            for (int i = m - 2; i >= 0; i--) R[i] = R[i + 1] * scores.get(i + 1);
            
            for (int i = 0; i < m; i++) {
                res[i] = L[i] * R[i];
                System.out.println(scores.get(i) + " -> " + res[i]);
            }
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        P4 obj = new P4(sc);
        obj.solve();
    }
}
