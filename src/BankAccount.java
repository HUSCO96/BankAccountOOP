import java.util.ArrayList;
import java.util.List;

public abstract class BankAccount {

    private static int  nextAccountNumber = 1000;
    private final String accountNumber;
    private double balance;
    private String accountHolderName;
    private List<String> transactionHistory;

    public BankAccount(String name){
        this.accountHolderName = name;
        this.accountNumber = generateAccountNumber();
        this.balance = 300;
        this.transactionHistory = new ArrayList<>();

    }





    private static String generateAccountNumber(){
        return "ABC-" + nextAccountNumber++;
    }
    public void deposit(double amount){
        if(amount > 0){
            balance += amount;
            addTransaction("Deposited " + amount);
            System.out.println("Deposited: " + amount);
        }
        else{
            System.out.println("❌ Invalid deposit amount.");
        }


    }

    public abstract boolean withdraw(double amount) throws InvalidAmountException;

    public String getAccountNumber(){
      return accountNumber;
    }

    public double getBalance(){
      return balance;
    }

    protected void reduceBalance(double amount){
        this.balance -= amount;
    }

    public String getAccountHolderName(){

        return accountHolderName;
    }

    public void addTransaction(String transaction){
        transactionHistory.add(transaction);
    }

    public void printTransactionHistory(){

        System.out.println("Transaction history for account: " + accountNumber);

        if (transactionHistory.isEmpty()){
            System.out.println("There is no transaction for ");
        }

        else{
            for(String T : transactionHistory ){

                System.out.println("• " + T);
        }


        }
    }

}
