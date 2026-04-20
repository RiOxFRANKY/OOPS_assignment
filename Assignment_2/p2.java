import java.util.*;

public class p2 {
    class Node {
        int data;
        Node next;
        Node(int d) {
            data = d;
            next = null;
        }
    }
    
    Node head = null;
    Node tail = null;
    
    public void addNode(int data) {
        Node newNode = new Node(data);
        if(head == null) {
            head = newNode;
            tail = newNode;
            newNode.next = head;
        } else {
            tail.next = newNode;
            tail = newNode;
            tail.next = head;
        }
    }
    
    public int sumEven() {
        if(head == null) return 0;
        int sum = 0;
        Node current = head;
        do {
            if(current.data % 2 == 0) {
                sum += current.data;
            }
            current = current.next;
        } while(current != head);
        
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        p2 list = new p2();
        System.out.print("Enter number of values: ");
        int n = sc.nextInt();
        for(int i=0; i<n; i++) {
            System.out.print("Enter value: ");
            list.addNode(sc.nextInt());
        }
        
        System.out.println("Sum of all even numbers = " + list.sumEven());
    }
}
