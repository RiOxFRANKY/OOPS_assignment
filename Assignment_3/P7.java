import java.util.Scanner;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

interface Task7 {
    void solve();
}

abstract class Program7 implements Task7 {
    protected int n;
    public Program7(int n) { this.n = n; }
}

class ModFB {
    private int n;
    private int i = 1;
    private Lock lk = new ReentrantLock();
    private Condition c = lk.newCondition();

    public ModFB(int n) { this.n = n; }

    public void fb() {
        while (true) {
            lk.lock();
            try {
                if (i > n) return;
                if (i % 5 == 0 && i % 7 == 0) { System.out.println("fizzbuzz"); i++; c.signalAll(); }
                else { c.await(); }
            } catch (Exception e) {} finally { lk.unlock(); }
        }
    }

    public void f() {
        while (true) {
            lk.lock();
            try {
                if (i > n) return;
                if (i % 5 == 0 && i % 9 != 0 && !(i % 5 == 0 && i % 7 == 0)) { System.out.println("fizz"); i++; c.signalAll(); }
                else { c.await(); }
            } catch (Exception e) {} finally { lk.unlock(); }
        }
    }

    public void b() {
        while (true) {
            lk.lock();
            try {
                if (i > n) return;
                if (i % 7 == 0 && i % 3 != 0 && !(i % 5 == 0 && i % 7 == 0)) { System.out.println("buzz"); i++; c.signalAll(); }
                else { c.await(); }
            } catch (Exception e) {} finally { lk.unlock(); }
        }
    }

    public void num() {
        while (true) {
            lk.lock();
            try {
                if (i > n) return;
                boolean a = i % 5 == 0 && i % 7 == 0;
                boolean b = i % 5 == 0 && i % 9 != 0;
                boolean d = i % 7 == 0 && i % 3 != 0;
                
                if (!a && !b && !d) { System.out.println(i); i++; c.signalAll(); }
                else { c.await(); }
            } catch (Exception e) {} finally { lk.unlock(); }
        }
    }
}

public class P7 extends Program7 {

    public P7(int n) { super(n); }

    @Override
    public void solve() {
        ModFB fb = new ModFB(n);
        
        Thread t1 = new Thread(() -> fb.fb());
        Thread t2 = new Thread(() -> fb.f());
        Thread t3 = new Thread(() -> fb.b());
        Thread t4 = new Thread(() -> fb.num());
        
        t1.start(); t2.start(); t3.start(); t4.start();
        
        try { t1.join(); t2.join(); t3.join(); t4.join(); } catch (Exception e) {}
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("n:");
            int max = sc.nextInt();
            P7 obj = new P7(max);
            obj.solve();
        }
    }
}
