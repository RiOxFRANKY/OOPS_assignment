import java.util.*;

class Account {
    int accountNo;
    double balance;
    double interestRate;
    
    public void calculateInterest() {
        double interest = balance * (interestRate / 100);
        System.out.println("Interest for account " + accountNo + " is " + interest);
    }
    
    public void display() {
        System.out.println("Account: " + accountNo + ", Balance: " + balance);
    }
}

class SavingsAccount extends Account {
    public SavingsAccount(int acc, double bal) {
        this.accountNo = acc;
        this.balance = bal;
        this.interestRate = 4.0; 
    }
}

class CurrentAccount extends Account {
    double overdraftLimit = 5000;
    public CurrentAccount(int acc, double bal) {
        this.accountNo = acc;
        this.balance = bal;
        this.interestRate = 2.0;
    }
    public void displayOverdraftAmount() {
        System.out.println("Account " + accountNo + " Overdraft amount: " + overdraftLimit);
    }
}

public class p4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Account[] accounts = new Account[100];
        int count = 0;
        
        while(true) {
            System.out.println("\n--- Bank Menu ---");
            System.out.println("1. Add Account");
            System.out.println("2. Verify Account");
            System.out.println("3. Display All Accounts");
            System.out.println("4. Calculate Interest");
            System.out.println("5. Exit");
            System.out.print("Choice: ");
            int ch = sc.nextInt();
            
            if(ch == 1) {
                System.out.print("Enter Account No: ");
                int acc = sc.nextInt();
                System.out.print("Enter Balance: ");
                double bal = sc.nextDouble();
                System.out.print("Type (1 for Savings, 2 for Current): ");
                int type = sc.nextInt();
                if(type == 1) {
                    accounts[count++] = new SavingsAccount(acc, bal);
                } else {
                    accounts[count++] = new CurrentAccount(acc, bal);
                }
                System.out.println("Account added successfully.");
            }
            else if(ch == 2) {
                System.out.print("Enter Account No to verify: ");
                int acc = sc.nextInt();
                boolean found = false;
                for(int i=0; i<count; i++) {
                    if(accounts[i].accountNo == acc) {
                        found = true;
                        System.out.println("Account " + acc + " exists.");
                        break;
                    }
                }
                if(!found) System.out.println("Account not found.");
            }
            else if(ch == 3) {
                System.out.println("--- All Accounts ---");
                for(int i=0; i<count; i++) {
                    accounts[i].display();
                    if(accounts[i] instanceof CurrentAccount) {
                        ((CurrentAccount)accounts[i]).displayOverdraftAmount();
                    }
                }
            }
            else if(ch == 4) {
                for(int i=0; i<count; i++) {
                    accounts[i].calculateInterest();
                }
            }
            else if(ch == 5) {
                System.out.println("Exiting...");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }
}
