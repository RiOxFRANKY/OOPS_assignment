import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;

interface Task3 {
    void solve();
}

abstract class Program3 implements Task3 {
    protected Scanner sc;
    
    public Program3(Scanner sc) {
        this.sc = sc;
    }
}

class Node {
    String name;
    Node left;
    Node right;
    
    public Node(String name) {
        this.name = name;
    }
}

public class P3 extends Program3 {
    
    private int idx = 0;
    private Map<String, Integer> map = new HashMap<>();

    public P3(Scanner sc) {
        super(sc);
    }
    
    @Override
    public void solve() {
        System.out.println("Enter preorder:");
        String[] pre = sc.nextLine().split(" ");
        
        System.out.println("Enter inorder:");
        String[] in = sc.nextLine().split(" ");
        
        for (int i = 0; i < in.length; i++) {
            map.put(in[i], i);
        }
        
        Node root = makeTree(pre, in, 0, in.length - 1);
        
        Map<Integer, List<String>> depthMap = new HashMap<>();
        dfs(root, 0, depthMap);
        
        for (Map.Entry<Integer, List<String>> e : depthMap.entrySet()) {
            if (e.getValue().size() > 1) {
                System.out.println("Gen " + e.getKey() + ": " + e.getValue());
            }
        }
    }
    
    private Node makeTree(String[] pre, String[] in, int start, int end) {
        if (start > end) return null;
        
        String val = pre[idx++];
        Node n = new Node(val);
        
        if (start == end) return n;
        
        int inIdx = map.get(val);
        
        n.left = makeTree(pre, in, start, inIdx - 1);
        n.right = makeTree(pre, in, inIdx + 1, end);
        
        return n;
    }
    
    private void dfs(Node n, int d, Map<Integer, List<String>> m) {
        if (n == null) return;
        m.putIfAbsent(d, new ArrayList<>());
        m.get(d).add(n.name);
        dfs(n.left, d + 1, m);
        dfs(n.right, d + 1, m);
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        P3 obj = new P3(sc);
        obj.solve();
    }
}
