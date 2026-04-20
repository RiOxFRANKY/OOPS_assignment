import java.util.Scanner;
import java.util.concurrent.locks.ReentrantReadWriteLock;

interface Task8 {
    void solve();
}

abstract class Program8 implements Task8 {
    protected int n;
    public Program8(int n) { this.n = n; }
}

class NB {
    private String m = "Empty";
    private ReentrantReadWriteLock lk = new ReentrantReadWriteLock();

    public void read(String id) {
        boolean r = false;
        while (!r) {
            if (lk.readLock().tryLock()) {
                r = true;
                try {
                    System.out.println(id + " -> " + m);
                    Thread.sleep(800);
                } catch (Exception e) {} finally { lk.readLock().unlock(); }
            } else {
                System.out.println(id + " waiting");
                try { Thread.sleep(400); } catch (Exception e) {}
            }
        }
    }

    public void write(String id, String content) {
        boolean w = false;
        while (!w) {
            if (lk.writeLock().tryLock()) {
                w = true;
                try {
                    System.out.println(id + " writing");
                    Thread.sleep(1700);
                    m = content;
                    System.out.println(id + " done");
                } catch (Exception e) {} finally { lk.writeLock().unlock(); }
            } else {
                System.out.println(id + " waiting to write");
                try { Thread.sleep(400); } catch (Exception e) {}
            }
        }
    }
}

public class P8 extends Program8 {

    public P8(int n) { super(n); }

    @Override
    public void solve() {
        NB b = new NB();
        
        for (int i = 0; i < n; i++) {
            final int id = i;
            Thread t = new Thread(() -> {
                try { Thread.sleep((long)(Math.random() * 900)); } catch (Exception e) {}
                b.read("R" + id);
            });
            t.start();
        }
        
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Msg A:");
            String mA = sc.nextLine();
            Thread wa = new Thread(() -> b.write("WA", mA));
            
            System.out.println("Msg B:");
            String mB = sc.nextLine();
            Thread wb = new Thread(() -> b.write("WB", mB));
            
            wa.start();
            wb.start();
        }
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("readers:");
            int n = sc.nextInt();
            P8 obj = new P8(n);
            obj.solve();
        }
    }
}
