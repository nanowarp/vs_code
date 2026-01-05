import java.util.*;

class Account {
    private String accountNumber;
    private String name;
    private double balance;
    private List<String> statement;

    public Account(String accountNumber, String name) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = 0.0;
        this.statement = new ArrayList<>();
        statement.add("Account created for " + name + " | Acc No: " + accountNumber);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
        statement.add("Deposited: " + amount + " | Balance: " + balance);
    }

    public boolean withdraw(double amount) {
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        statement.add("Withdrawn: " + amount + " | Balance: " + balance);
        return true;
    }

    public void addStatement(String msg) {
        statement.add(msg);
    }

    public void printStatement() {
        System.out.println("\n---- Account Statement for " + name + " ----");
        for (String s : statement) {
            System.out.println(s);
        }
        System.out.println("-------------------------------------------\n");
    }
}

class Bank {
    private Map<String, Account> accounts = new HashMap<>();
    private int accountCounter = 1001;

    public Account openAccount(String name) {
        String accNo = "ACC" + accountCounter++;
        Account acc = new Account(accNo, name);
        accounts.put(accNo, acc);
        return acc;
    }

    public Account getAccount(String accNo) {
        return accounts.get(accNo);
    }

    public boolean transfer(String fromAcc, String toAcc, double amount) {
        Account a1 = accounts.get(fromAcc);
        Account a2 = accounts.get(toAcc);

        if (a1 == null || a2 == null) return false;
        if (!a1.withdraw(amount)) return false;

        a2.deposit(amount);
        a1.addStatement("Transferred " + amount + " to " + toAcc);
        a2.addStatement("Received " + amount + " from " + fromAcc);
        return true;
    }
}

public class Banking {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        while (true) {
            System.out.println("\n----- Banking System -----");
            System.out.println("1. Open Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Transfer Money");
            System.out.println("5. View Account Statement");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    Account acc = bank.openAccount(name);
                    System.out.println("Account opened successfully! Account Number: " + acc.getAccountNumber());
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    String dAcc = sc.nextLine();
                    Account d = bank.getAccount(dAcc);
                    if (d == null) {
                        System.out.println("Invalid account!");
                        break;
                    }
                    System.out.print("Enter amount to deposit: ");
                    double damt = sc.nextDouble();
                    d.deposit(damt);
                    System.out.println("Deposit Successful.");
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    String wAcc = sc.nextLine();
                    Account w = bank.getAccount(wAcc);
                    if (w == null) {
                        System.out.println("Invalid account!");
                        break;
                    }
                    System.out.print("Enter amount to withdraw: ");
                    double wamt = sc.nextDouble();
                    if (w.withdraw(wamt)) System.out.println("Withdraw Successful.");
                    else System.out.println("Insufficient Balance.");
                    break;

                case 4:
                    System.out.print("Enter Sender Account Number: ");
                    String sAcc = sc.nextLine();

                    System.out.print("Enter Receiver Account Number: ");
                    String rAcc = sc.nextLine();

                    System.out.print("Enter amount: ");
                    double amt = sc.nextDouble();

                    if (bank.transfer(sAcc, rAcc, amt))
                        System.out.println("Transfer Successful.");
                    else
                        System.out.println("Transfer Failed! Check details & balance.");
                    break;

                case 5:
                    System.out.print("Enter Account Number: ");
                    String stAcc = sc.nextLine();
                    Account st = bank.getAccount(stAcc);
                    if (st == null) {
                        System.out.println("Invalid account!");
                        break;
                    }
                    st.printStatement();
                    break;

                case 6:
                    System.out.println("Thanks for using the Banking System!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
            sc.close();
        }
    }
}