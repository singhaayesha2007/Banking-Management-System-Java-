import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankingService service = new BankingService();
        while (true) {
            System.out.println("\n--- Banking System ---");
            System.out.println("1. Create Account");
            System.out.println("2. Search Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Transfer");
            System.out.println("6. View All Accounts");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt(); sc.nextLine();
            if (ch == 7) { System.out.println("Thank you!"); break; }
            System.out.print("Enter Account No: ");
            String accNo = sc.nextLine();
            if (ch == 1) {
                System.out.print("Enter Name: "); String name = sc.nextLine();
                System.out.print("Enter Type (Saving/Current): "); String type = sc.nextLine();
                System.out.print("Enter Initial Balance: "); double bal = sc.nextDouble();
                if (service.createAccount(accNo, name, type, bal)) System.out.println("Account Created!");
                else System.out.println("Account Already Exists!");
            } else if (ch == 2) {
                BankAccount a = service.searchAccount(accNo);
                if (a != null) System.out.println("Found: " + a.getHolderName() + " | " + a.getAccountType() + " | Balance: " + a.getBalance());
                else System.out.println("Not Found!");
            } else if (ch == 3) {
                System.out.print("Enter Amount: "); double amt = sc.nextDouble();
                System.out.println(service.deposit(accNo, amt) ? "Deposited!" : "Failed!");
            } else if (ch == 4) {
                System.out.print("Enter Amount: "); double amt = sc.nextDouble();
                System.out.println(service.withdraw(accNo, amt) ? "Withdrawn!" : "Failed! Check Balance.");
            } else if (ch == 5) {
                System.out.print("Enter To Account No: "); String to = sc.nextLine();
                System.out.print("Enter Amount: "); double amt = sc.nextDouble();
                System.out.println(service.transfer(accNo, to, amt) ? "Transferred!" : "Transfer Failed!");
            } else if (ch == 6) {
                for (BankAccount a : service.getAllAccounts()) {
                    System.out.println(a.getAccountNumber() + " | " + a.getHolderName() + " | " + a.getAccountType() + " | " + a.getBalance());
                }
            }
        }
        sc.close();
    }
}