public class CurrentAccount extends BankAccount {
    public CurrentAccount(String name) {
        super(name);
    }

    @Override
    public boolean withdraw(double amount) throws InvalidAmountException {


        if(amount < 0){
            throw new InvalidAmountException("Amount most be greater then 0");
        }
        if (getBalance() - amount >= -500) {
            reduceBalance(amount);
            addTransaction("Withdrew: " + amount);
            System.out.println("✅ Withdrew: " + amount);
            return true;
        } else {
            throw new InvalidAmountException("Overdraft limit exceeded.");
        }
    }


}

