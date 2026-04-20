class BankAccount:
    def __init__(self, account_no, balance=0, pin="0000"):
        self.account_no = account_no
        self._balance = balance
        self._pin = pin

    def deposit(self, amount):
        if amount > 0:
            self._balance += amount
            return f"Balance: {self._balance}"
        return "Invalid deposit"

    def withdraw(self, amount, pin):
        if pin != self._pin:
            return "Incorrect PIN"
        if amount > self._balance:
            return "Insufficient balance"
        self._balance -= amount
        return f"Balance: {self._balance}"

    def get_balance(self, pin):
        if pin != self._pin:
            return "Incorrect PIN"
        return f"Balance: {self._balance}"

    def change_pin(self, old_pin, new_pin):
        if old_pin == self._pin:
            self._pin = new_pin
            return "PIN changed successfully"
        return "Incorrect old PIN"



class SavingsAccount(BankAccount):
    def __init__(self, account_no, balance=0, pin="0000", interest_rate=0.05):
        super().__init__(account_no, balance, pin)
        self.interest_rate = interest_rate

    def add_interest(self):
        interest = self._balance * self.interest_rate
        self._balance += interest
        return f"Balance after interest: {self._balance}"



class FeeSavingsAccount(SavingsAccount):
    def __init__(self, account_no, balance=0, pin="0000", interest_rate=0.05, fee=10):
        super().__init__(account_no, balance, pin, interest_rate)
        self.fee = fee

    def withdraw(self, amount, pin):
        total = amount + self.fee
        return super().withdraw(total, pin)



acc_no = input("Enter Account Number: ")
balance = float(input("Enter initial balance: "))
pin = input("Set your PIN: ")
interest = float(input("Enter interest rate (e.g., 0.05): "))
fee = float(input("Enter withdrawal fee: "))

acc = FeeSavingsAccount(acc_no, balance, pin, interest, fee)

print("\nAccount created successfully!")

while True:
    print("\n1. Deposit")
    print("2. Withdraw")
    print("3. Check Balance")
    print("4. Add Interest")
    print("5. Change PIN")
    print("6. Show Account Number")
    print("7. Exit")

    choice = input("Enter choice: ")

    if choice == '1':
        amt = float(input("Enter amount: "))
        print(acc.deposit(amt))

    elif choice == '2':
        amt = float(input("Enter amount: "))
        p = input("Enter PIN: ")
        print(acc.withdraw(amt, p))

    elif choice == '3':
        p = input("Enter PIN: ")
        print(acc.get_balance(p))

    elif choice == '4':
        print(acc.add_interest())

    elif choice == '5':
        old = input("Enter old PIN: ")
        new = input("Enter new PIN: ")
        print(acc.change_pin(old, new))

    elif choice == '6':
        print("Account Number:", acc.account_no)

    elif choice == '7':
        print("Exiting...")
        break

    else:
        print("Invalid choice")