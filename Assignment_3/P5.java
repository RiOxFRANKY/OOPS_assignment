import java.util.Scanner;

interface Task5 {
    void solve();
}

abstract class Program5 implements Task5 {
    protected int x = 0;
}

public class P5 extends Program5 {

    private final Object lk = new Object();
    
    class T1 extends Thread {
        private Scanner sc;
        
        public T1(Scanner sc) {
            this.sc = sc;
        }
        
        @Override
        public void run() {
            synchronized (lk) {
                System.out.println("inc:");
                int val = sc.nextInt();
                x += val;
            }
        }
    }
    
    class T2 extends Thread {
        private int val;
        
        public T2(int val) {
            this.val = val;
        }
        
        @Override
        public void run() {
            synchronized (lk) {
                x -= val;
                System.out.println("dec " + val);
            }
        }
    }
    
    @Override
    public void solve() {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 3; i++) {
            x = 0;
            
            Thread a = new T1(sc);
            Thread b = new T1(sc);
            Thread c = new T2(5);
            Thread d = new T2(5);
            
            a.start();
            b.start();
            c.start();
            d.start();
            
            try {
                a.join(); b.join(); c.join(); d.join();
            } catch (Exception e) {}
            
            System.out.println("val: " + x);
        }
    }
    
    public static void main(String[] args) {
        P5 obj = new P5();
        obj.solve();
    }
}
