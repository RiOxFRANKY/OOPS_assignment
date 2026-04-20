import java.util.*;

public class p3 {
    static class Node {
        String data; 
        Node left, right;
        Node(String d) {
            data = d;
            left = right = null;
        }
    }
    
    public static void findPaths(Node root, String path, List<String> paths) {
        if(root == null) return;
        
        path += root.data;
        
        if(root.left == null && root.right == null) {
            paths.add(path);
        } else {
            path += "->";
            findPaths(root.left, path, paths);
            findPaths(root.right, path, paths);
        }
    }

    public static Node buildTree(java.util.Scanner sc) {
        String input = sc.next();
        if (input.equalsIgnoreCase("null")) {
            return null;
        }
        Node node = new Node(input);
        System.out.print("Enter left child of " + input + " (or 'null'): ");
        node.left = buildTree(sc);
        System.out.print("Enter right child of " + input + " (or 'null'): ");
        node.right = buildTree(sc);
        return node;
    }

    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.print("Enter root node data (or 'null'): ");
        Node root = buildTree(sc);
        
        List<String> paths = new ArrayList<String>();
        findPaths(root, "", paths);
        
        System.out.print("Output: [");
        for(int i=0; i<paths.size(); i++) {
            System.out.print("\"" + paths.get(i) + "\"");
            if(i != paths.size()-1) System.out.print(",");
        }
        System.out.println("]");
    }
}
