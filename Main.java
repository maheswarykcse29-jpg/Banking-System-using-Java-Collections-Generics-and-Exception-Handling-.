import java.util.*;
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String msg) {
        super(msg);
    }
}
class AccountNotFoundException extends Exception {
    public AccountNotFoundException(String msg) {
        super(msg);
    }
}
class Account {
    int accNo;
    String name;
    double balance;
    Account(int accNo, String name, double balance) {
        this.accNo = accNo;
        this.name = name;
        this.balance = balance;
    }
    void display() {
        System.out.println(accNo + " " + name + " Balance: " + balance);
    }
}
class Bank {
    ArrayList<Account> accounts = new ArrayList<>();
    void addAccount(Account acc) {
        accounts.add(acc);
        System.out.println("Account created!");
    }
    Account findAccount(int accNo) throws AccountNotFoundException {
        for (Account a : accounts) {
            if (a.accNo == accNo) return a;
        }
        throw new AccountNotFoundException("Account not found!");
    }
    void deposit(int accNo, double amt) throws AccountNotFoundException {
        Account a = findAccount(accNo);
        a.balance += amt;
        System.out.println("Deposited!");
    }
    void withdraw(int accNo, double amt)
            throws AccountNotFoundException, InsufficientBalanceException {
        Account a = findAccount(accNo);
        if (a.balance < amt) {
            throw new InsufficientBalanceException("Insufficient balance!");
        }
        a.balance -= amt;
        System.out.println("Withdrawn!");
    }
    void displayAll() {
        for (Account a : accounts) {
            a.display();
        }
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank b1 = new Bank();
        while (true) {
            System.out.println("\n1.Create\n2.Display\n3.Deposit\n4.Withdraw\n5.Exit");
            int ch = sc.nextInt();
            try {
                switch (ch) {
                    case 1:
                        System.out.print("Acc No: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Name: ");
                        String name = sc.nextLine();
                        System.out.print("Balance: ");
                        double bal = sc.nextDouble();
                        b1.addAccount(new Account(id, name, bal));
                        break;
                    case 2:
                        b1.displayAll();
                        break;
                    case 3:
                        System.out.print("Acc No: ");
                        int d = sc.nextInt();
                        System.out.print("Amount: ");
                        double damt = sc.nextDouble();
                        b1.deposit(d, damt);
                        break;
                    case 4:
                        System.out.print("Acc No: ");
                        int w = sc.nextInt();
                        System.out.print("Amount: ");
                        double wamt = sc.nextDouble();
                        b1.withdraw(w, wamt);
                        break;
                    case 5:
                        return;
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
