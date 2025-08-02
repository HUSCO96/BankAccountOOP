public class SavingsAccount extends BankAccount {
    public SavingsAccount(String name) {
        super(name);
    }

    @Override
    public boolean withdraw(double amount) throws InvalidAmountException {

        if (amount <= 0) {
            throw new InvalidAmountException("Amount must be greater than 0.");
        }

        if(getBalance() - amount >= 100){
            reduceBalance(amount);

            addTransaction("Withdrew: " + amount);
            System.out.println("✅ Withdrew: " + amount);

            return true;


        }
        else{
            throw new InvalidAmountException("Overdraft limit exceeded.");
        }

    }



}
