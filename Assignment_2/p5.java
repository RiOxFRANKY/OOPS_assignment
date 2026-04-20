import java.util.*;

class Customer {
    int id;
    String name;
    double currentLoanAmount;
    String phone;
    double creditLimit;
    
    public Customer(int id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.currentLoanAmount = 0;
        this.creditLimit = 10000; 
    }
    
    public boolean askForLoan(double amount) {
        if(currentLoanAmount + amount <= creditLimit) {
            currentLoanAmount += amount;
            return true;
        }
        return false;
    }
    
    public void displayDetails() {
        System.out.println("Credit Limit: " + creditLimit);
        System.out.println("Current Loan: " + currentLoanAmount);
        System.out.println("Loan amount you can still seek: " + (creditLimit - currentLoanAmount));
    }
    
    public String toString() {
        return name;
    }
}

class PrivilegedCustomer extends Customer {
    public PrivilegedCustomer(int id, String name, String phone) {
        super(id, name, phone);
        this.creditLimit = 50000; 
    }
}

public class p5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Customer[] customers = new Customer[100];
        int count = 0;
        
        while(true) {
            System.out.println("\n1. Add normal customer");
            System.out.println("2. Add privileged customer");
            System.out.println("3. Ask for loan");
            System.out.println("4. Display loan details");
            System.out.println("5. Change Name/Phone");
            System.out.println("6. Print all customers");
            System.out.println("7. Exit");
            System.out.print("Choice: ");
            int ch = sc.nextInt();
            
            if(ch == 1) {
                System.out.print("ID: "); int id = sc.nextInt();
                System.out.print("Name: "); String name = sc.next();
                System.out.print("Phone: "); String phone = sc.next();
                customers[count++] = new Customer(id, name, phone);
                System.out.println("Customer added.");
            } else if (ch == 2) {
                System.out.print("ID: "); int id = sc.nextInt();
                System.out.print("Name: "); String name = sc.next();
                System.out.print("Phone: "); String phone = sc.next();
                customers[count++] = new PrivilegedCustomer(id, name, phone);
                System.out.println("Privileged Customer added.");
            } else if (ch == 3) {
                System.out.print("Enter ID: "); int id = sc.nextInt();
                for(int i=0; i<count; i++) {
                    if(customers[i].id == id) {
                        System.out.print("Amount of loan: ");
                        double amt = sc.nextDouble();
                        if(customers[i].askForLoan(amt)) {
                            System.out.println("Loan granted.");
                        } else {
                            System.out.println("Loan denied. Credit limit exceeded!");
                        }
                    }
                }
            } else if (ch == 4) {
                System.out.print("Enter ID: "); int id = sc.nextInt();
                for(int i=0; i<count; i++) {
                    if(customers[i].id == id) {
                        customers[i].displayDetails();
                    }
                }
            } else if (ch == 5) {
                System.out.print("Enter ID: "); int id = sc.nextInt();
                for(int i=0; i<count; i++) {
                    if(customers[i].id == id) {
                        System.out.print("New Name: "); customers[i].name = sc.next();
                        System.out.print("New Phone: "); customers[i].phone = sc.next();
                        System.out.println("Details updated.");
                    }
                }
            } else if (ch == 6) {
                for(int i=0; i<count; i++) {
                    System.out.println(customers[i].toString());
                }
            } else if (ch == 7) {
                break;
            }
        }
    }
}
