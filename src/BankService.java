import java.util.ArrayList;
import java.util.List;

public class BankService {
    private List<BankAccount> accounts;
    private InputUtils utils;


    public BankService() {
        this.accounts = new ArrayList<>();
        this.utils = new InputUtils();
    }

    public void createAccounts() {

        String account = utils.getString("Enter account : Saving or currentaccount ");
        String accountName = utils.getString("Enter account name: ");

        if (account.equalsIgnoreCase("saving")) {


            accounts.add(new SavingsAccount(accountName));
        } else if (account.equalsIgnoreCase("currentaccount")) {


            accounts.add(new CurrentAccount(accountName));

        } else {
            System.out.println("Please choose right type of account");
        }


    }

    public BankAccount findAccount(String accountNumber) {

        for (BankAccount account : accounts) {
            if (account.getAccountNumber().equalsIgnoreCase(accountNumber)) {

                return account;

            }
        }
        return null;
    }

    public void deposit() {

        String accountNumber = utils.getString("Enter account number: ");
        double amount = utils.getDouble("Enter amount: ");

        BankAccount account = findAccount(accountNumber);

        if (account != null) {
            account.deposit(amount);
            System.out.println("Succed");
        } else {
            System.out.println("Account not found");
        }


    }

    public void withDrawal() {

        try {


            String accountNumber = utils.getString("Enter account number: ");
            double amount = utils.getDouble("Enter amount: ");

            BankAccount account = findAccount(accountNumber);

            if (account == null) {

                throw new AccountNotFoundException("Account not found");
            }
            account.withdraw(amount);
            System.out.println("Succed");
        } catch (InvalidAmountException | AccountNotFoundException e) {
            System.out.println("wrong " + e.getMessage());


        }
    }


    public void showbalance() {

        String accountNumber = utils.getString("Enter account number: ");
        BankAccount account = findAccount(accountNumber);

        if (account != null) {
            System.out.println(account.getBalance());
        } else {
            System.out.println("Account not found");


        }
    }

    public void registerTransaction() {
        String accountNumber = utils.getString("Enter account number: ");

        BankAccount account = findAccount(accountNumber);

        if (account != null) {
            account.printTransactionHistory();
        } else {
            System.out.println("Account not found");
        }
    }


    public void showAccount() {

        String accountName = utils.getString("Enter account name: ");

        BankAccount account = findAccountName(accountName);

        if (account != null) {
            System.out.println(account.getAccountNumber());
        } else {
            System.out.println("Account not found");
        }

    }

    public BankAccount findAccountName(String accountName) {

        for (BankAccount account : accounts) {
            if (account.getAccountHolderName().equalsIgnoreCase(accountName)) {

                return account;

            }
        }
        return null;
    }


    public void transferMoney() {

            try {
                String account1 = utils.getString("Enter sender account number: ");
                String account2 = utils.getString("Enter receiver account number: ");

                BankAccount senderAccount = findAccount(account1);
                BankAccount receiverAccount = findAccount(account2);

                if (senderAccount == null || receiverAccount == null) {
                    throw new AccountNotFoundException("❌ One or both accounts not found.");
                }

                if (senderAccount == receiverAccount) {
                    throw new SameAccountTransferException("❌ Cannot transfer to the same account.");
                }

                double amount = utils.getDouble("Enter the amount you want to transfer: ");
                if (amount <= 0) {
                    throw new InvalidAmountException("❌ Invalid amount.");
                }

                boolean success = senderAccount.withdraw(amount);

                if (success) {
                    receiverAccount.deposit(amount);
                    senderAccount.addTransaction("Transferred " + amount + " to " + receiverAccount.getAccountNumber());
                    receiverAccount.addTransaction("Received " + amount + " from " + senderAccount.getAccountNumber());
                    System.out.println("✅ Transfer completed.");
                } else {
                    System.out.println("❌ Transfer failed.");
                }

            } catch (AccountNotFoundException | SameAccountTransferException | InvalidAmountException e) {
                System.out.println(e.getMessage());
            }
        }


    }



