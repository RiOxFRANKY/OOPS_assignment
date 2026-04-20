import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Comparator;
import java.util.Map;

interface Task2 {
    void solve();
}

abstract class Program2 implements Task2 {
    protected String path;
    protected Scanner sc;
    
    public Program2(Scanner sc) {
        this.sc = sc;
    }
}

public class P2 extends Program2 {

    public P2(Scanner sc) {
        super(sc);
    }
    
    @Override
    public void solve() {
        System.out.println("Enter file path:");
        path = sc.nextLine();
        
        TreeMap<String, Integer> map = new TreeMap<>(new Comparator<String>() {
            @Override
            public int compare(String a, String b) {
                return b.compareTo(a);
            }
        });
        
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] words = line.toLowerCase().split("\\W+");
                for (String w : words) {
                    if (!w.isEmpty()) {
                        map.put(w, map.getOrDefault(w, 0) + 1);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }
        
        if (map.isEmpty()) {
            System.out.println("Empty.");
            return;
        }
        
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
        
        Map.Entry<String, Integer> max = null;
        Map.Entry<String, Integer> min = null;
        
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (max == null || entry.getValue() > max.getValue()) max = entry;
            if (min == null || entry.getValue() < min.getValue()) min = entry;
        }
        
        System.out.println("Max: " + max.getKey() + " (" + max.getValue() + ")");
        System.out.println("Min: " + min.getKey() + " (" + min.getValue() + ")");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        P2 obj = new P2(sc);
        obj.solve();
    }
}
