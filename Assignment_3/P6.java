import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

interface Task6 {
    void solve();
}

abstract class Program6 implements Task6 {
    protected int n;
    public Program6(int n) { this.n = n; }
}

class FB {
    private int n;
    private int i = 1;
    private Lock lk = new ReentrantLock();
    private Condition c = lk.newCondition();

    public FB(int n) { this.n = n; }

    public void f() {
        while (true) {
            lk.lock();
            try {
                if (i > n) return;
                if (i % 3 == 0 && i % 5 != 0) { System.out.println("fizz"); i++; c.signalAll(); }
                else { c.await(); }
            } catch (Exception e) {} finally { lk.unlock(); }
        }
    }

    public void b() {
        while (true) {
            lk.lock();
            try {
                if (i > n) return;
                if (i % 3 != 0 && i % 5 == 0) { System.out.println("buzz"); i++; c.signalAll(); }
                else { c.await(); }
            } catch (Exception e) {} finally { lk.unlock(); }
        }
    }

    public void fb() {
        while (true) {
            lk.lock();
            try {
                if (i > n) return;
                if (i % 3 == 0 && i % 5 == 0) { System.out.println("fizzbuzz"); i++; c.signalAll(); }
                else { c.await(); }
            } catch (Exception e) {} finally { lk.unlock(); }
        }
    }

    public void num() {
        while (true) {
            lk.lock();
            try {
                if (i > n) return;
                if (i % 3 != 0 && i % 5 != 0) { System.out.println(i); i++; c.signalAll(); }
                else { c.await(); }
            } catch (Exception e) {} finally { lk.unlock(); }
        }
    }
}

public class P6 extends Program6 {

    public P6(int n) { super(n); }

    @Override
    public void solve() {
        for (int k = 0; k < 2; k++) {
            FB fb = new FB(n);
            ExecutorService ex = Executors.newFixedThreadPool(4);

            ex.submit(() -> fb.f());
            ex.submit(() -> fb.b());
            ex.submit(() -> fb.fb());
            ex.submit(() -> fb.num());

            ex.shutdown();
            try { ex.awaitTermination(1, TimeUnit.MINUTES); } catch (Exception e) {}
        }
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("max:");
            int n = sc.nextInt();
            P6 obj = new P6(n);
            obj.solve();
        }
    }
}
