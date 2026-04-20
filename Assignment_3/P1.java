import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

interface Task1 {
    void solve();
}

abstract class Program1 implements Task1 {
    protected int n;
    protected int k;
    protected Scanner sc;
    
    public Program1(Scanner sc) {
        this.sc = sc;
    }
}

public class P1 extends Program1 {
    
    public P1(Scanner sc) {
        super(sc);
    }
    
    @Override
    public void solve() {
        System.out.println("Enter n:");
        n = sc.nextInt();
        System.out.println("Enter k:");
        k = sc.nextInt();
        
        int x = Math.min(n / 2, k);
        System.out.println("Max types of sweets Subham can eat: " + x);
        
        System.out.println("Possible combinations:");
        List<List<Integer>> combos = new ArrayList<>();
        backtrack(1, k, x, new ArrayList<>(), combos);
        
        for (int i = 0; i < Math.min(10, combos.size()); i++) {
            System.out.println(combos.get(i));
        }
    }
    
    private void backtrack(int start, int end, int left, List<Integer> curr, List<List<Integer>> res) {
        if (left == 0) {
            res.add(new ArrayList<>(curr));
            return;
        }
        for (int i = start; i <= end; i++) {
            curr.add(i);
            backtrack(i + 1, end, left - 1, curr, res);
            curr.remove(curr.size() - 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        P1 obj = new P1(sc);
        obj.solve();
    }
}
