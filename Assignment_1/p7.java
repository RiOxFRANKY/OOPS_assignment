import java.util.Scanner;

class BankAcct {
    private String accountNumber;
    private double balance;
    private static double interestRate;

    public BankAcct(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public static void setInterestRate(double rate) {
        interestRate = rate;
    }

    public static double getInterestRate() {
        return interestRate;
    }

    public double getBalance() {
        return balance;
    }

    public double calculateInterest() {
        return balance * interestRate / 100.0;
    }

    public void showData(){
        System.out.println("Account Number : " + this.accountNumber);
        System.out.println("Balance : " + this.balance);
    }
}

public class p7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        double initialRate = sc.nextDouble();
        BankAcct.setInterestRate(initialRate);
        System.out.println(BankAcct.getInterestRate());
        
        String accNum = sc.next();
        double bal = sc.nextDouble();
        BankAcct acc = new BankAcct(accNum, bal);
        
        System.out.println(acc.getBalance());
        System.out.println(acc.calculateInterest());
        
        double newRate = sc.nextDouble();
        BankAcct.setInterestRate(newRate);
        System.out.println(BankAcct.getInterestRate());
        System.out.println(acc.calculateInterest());
        
        sc.close();
    }
}
