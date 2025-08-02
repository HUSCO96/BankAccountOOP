import java.util.Scanner;

public class BankAccountManagementSystem {
    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);
        BankService bankService = new BankService();

        boolean login = true;
        while (login) {
            try {
                System.out.println("\n====== Welcome to the Bank System ======");
                System.out.println("1. Create Account");
                System.out.println("2. Deposit Money");
                System.out.println("3. Withdraw Money");
                System.out.println("4. Check Balance");
                System.out.println("5. Show account number");
                System.out.println("6. Show account history");
                System.out.println("7. Transfer Money");
                System.out.println("8. Exit");

                int option = InputUtils.getInt("Please choose an option (1-5): ");

                if (option == 1) {
                    bankService.createAccounts();
                } else if (option == 2) {
                    bankService.deposit();
                } else if (option == 3) {
                    bankService.withDrawal();
                } else if (option == 4) {
                    bankService.showbalance();
                } else if(option == 5) {
                    bankService.showAccount();
                } else if (option == 6) {
                    bankService.registerTransaction();
                } else if (option == 7){
                    bankService.transferMoney();
                } else {
                    login = false;
                }
            } catch(Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }
    }
}







