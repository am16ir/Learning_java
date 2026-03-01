import java.util.Scanner;
import java.util.ArrayList;
import java.time.*;

class Message {
    public static void ErrorMessage(){
        System.out.println("Operation Denied!");
    }
    public static void CompletionMessage (){
        System.out.println("Operation Successful!");
    }
}

abstract class account {

    static int countAccounts;
    int accountNumber;
    private String accountHolder;
    private double balance;
    private ArrayList<Transaction> transactions = new ArrayList<>();
    

    account (String accHolder,int bal){
        this.accountHolder = accHolder;
        this.balance = bal;
        this.accountNumber = ++countAccounts;
    }
    abstract void withdraw(double amount);
    abstract void calcMonthlyFee();

    double getBalance(){
        return balance;
    }

    void deposit(double amount){
        this.balance += amount;
        transactions.add(new Transaction
                (Transaction.TransactionType.DEPOSIT , amount, Integer.toString(this.accountNumber), null)
        );
        Message.CompletionMessage();
    }

    void Transfer (account To , double amount){
        if (this.balance - amount < 0){
            Message.ErrorMessage();
            return;
        }
        this.balance -= (amount + (0.01 * amount)); // Transfer fees
        To.balance += amount;

        this.transactions.add(new Transaction( // sender
                Transaction.TransactionType.TRANSFER, amount, Integer.toString(this.accountNumber),
                Integer.toString(To.accountNumber)
        ));

        To.transactions.add(new Transaction( // receiver
                Transaction.TransactionType.TRANSFER, amount, Integer.toString(this.accountNumber),
                Integer.toString(To.accountNumber)
        ));
        Message.CompletionMessage();
    }

    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }

    protected void changeBalance(double amount){
        this.balance += amount;
    }

    @Override
    public String toString(){
        return "Account #" + accountNumber +
                " | Holder: " + accountHolder +
                " | Balance: " + String.format("%.2f", balance);
    }

}


class SavingAccount extends account {
    SavingAccount(String accHolder, int bal) {
        super(accHolder, bal);
    }
    @Override
    void calcMonthlyFee() {
        double balance = getBalance();
        changeBalance(-(2.5/100 * balance));
    }

    @Override
    void withdraw(double amount) {
        double balance = getBalance();
        if (amount > 10.0 /100 * balance){ // cant withdraw more than 10%  per month
            Message.ErrorMessage();
            return;
        }

        changeBalance(-amount);
        getTransactions().add(new Transaction(
                Transaction.TransactionType.WITHDRAW , amount, Integer.toString(this.accountNumber), null
        ));
        Message.CompletionMessage();
    }
}


class CreditAccount extends account{

    CreditAccount (String accHol,int bal){
        super (accHol,bal);
    }


    @Override
    void withdraw(double amount) {
        double balance =  getBalance();
        if (balance - amount < -2000){
            Message.ErrorMessage();
            return;
        }
        changeBalance(-amount);
        getTransactions().add(new Transaction(
                Transaction.TransactionType.WITHDRAW , amount, Integer.toString(this.accountNumber), null
        ));
        Message.CompletionMessage();
    }

    @Override
    void calcMonthlyFee() {
        double balance = getBalance();
        changeBalance(-Math.abs(0.005/100 * balance));
    }
}


class Transaction {

    public enum TransactionType {
        DEPOSIT,
        WITHDRAW,
        TRANSFER,
    }
    LocalDateTime time ;
    String toAccount , fromAccount;
    double amount;
    TransactionType type;

    Transaction(TransactionType t,double am,String to , String from){
        this.time = LocalDateTime.now();
        this.toAccount = to;
        this.fromAccount = from;
        this.amount = am;
        this.type = t;
    }
    @Override
    public String toString() {

        String formattedTime = time.toLocalDate() + " " + time.toLocalTime().withNano(0);

        if (type == TransactionType.TRANSFER) {
            return "[" + formattedTime + "] "
                    + type
                    + " | Amount: " + String.format("%.2f", amount)
                    + " | From: " + fromAccount
                    + " -> To: " + toAccount;
        }
        else {
            return "[" + formattedTime + "] "
                    + type
                    + " | Amount: " + String.format("%.2f", amount)
                    + " | Account: " + toAccount;
        }
    }

}

class Bank {
    private ArrayList<account> accounts = new ArrayList<>();

     void createAccount(String accHolder, int bal, String typeOfAcc) {
        if (typeOfAcc.equalsIgnoreCase("Saving")) {
            accounts.add(new SavingAccount(accHolder, bal));
        }
        else if (typeOfAcc.equalsIgnoreCase("Credit")) {
            accounts.add(new CreditAccount(accHolder, bal));
        }
    }

     account findAccount(int accountNumber) {
        for (account acc : accounts) {
            if (acc.accountNumber == accountNumber) {
                return acc;
            }
        }
        System.out.println("No such account");
        return null;
    }

     void printAccounts(){
        for (account acc : accounts){
            System.out.println(acc);
        }
    }
      void printAccountHistory(account acc){
        for (Transaction trans : acc.getTransactions()){
            System.out.println(trans);
        }
    }

    void transfer (int accFrom,int accTo,double amount){
        account from = findAccount(accFrom);
        account to = findAccount(accTo);
        if (from == null || to == null)
            return;
        from.Transfer(to,amount);
    }

    void withdraw(int accFrom,double amount ){
         account from = findAccount(accFrom);
         from.withdraw(amount);
    }
    void deposit(int accFrom,double amount ){
         account from = findAccount(accFrom);
         from.deposit(amount);
    }
}





public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();


        int choice;
        while (true) {
            System.out.println("\n===== BANK SYSTEM MENU =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Print All Accounts");
            System.out.println("6. Print Account History");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter account holder name: ");
                String name = sc.nextLine();

                System.out.print("Enter initial balance: ");
                int balance = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter account type (Saving/Credit): ");
                String type = sc.nextLine();

                bank.createAccount(name, balance, type);
                System.out.println("Account created successfully.");
            }
            else if (choice == 2) {
                System.out.print("Enter account number: ");
                int depAcc = sc.nextInt();

                System.out.print("Enter deposit amount: ");
                double depAmount = sc.nextDouble();

                bank.deposit(depAcc, depAmount);
            }
            else if (choice == 3) {
                System.out.print("Enter account number: ");
                int witAcc = sc.nextInt();

                System.out.print("Enter withdraw amount: ");
                double witAmount = sc.nextDouble();

                bank.withdraw(witAcc, witAmount);
            }
            else if (choice == 4) {
                System.out.print("From account number: ");
                int from = sc.nextInt();

                System.out.print("To account number: ");
                int to = sc.nextInt();

                System.out.print("Enter amount: ");
                double amount = sc.nextDouble();

                bank.transfer(from, to, amount);
            }
            else if (choice == 5) {
                bank.printAccounts();
            }
            else if (choice == 6) {
                System.out.print("Enter account number: ");
                int histAcc = sc.nextInt();
                account acc = bank.findAccount(histAcc);
                if (acc != null) {
                    bank.printAccountHistory(acc);
                }
            }
            else
                break;

        }
        sc.close();

    }
}