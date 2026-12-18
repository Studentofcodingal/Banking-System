import java.util.Scanner;

public class BankingServices {
    public static void main(String[] args) {
        boolean infiniteloop = true; 
        double[] accountBalance = new double[1000];
        String[] accountName = new String[1000];
        int option, size = 100;
        while (infiniteloop) {
            System.out.println("Welcome to the Banking Service");
            System.out.println("Banking Menu Options : - ");
            System.out.println("1) Create Account");
            System.out.println("2) Change Account Name");
            System.out.println("3) Display Account Balance");
            System.out.println("4) Update Account Balance");
            System.out.println("5) Summary of all Account Details");
            System.out.println("6) Quit");

            Scanner sc = new Scanner(System.in);
            System.out.print("Enter your option to proceed ahead : - ");

            option = sc.nextInt();
            // switch case to perform banking operations
            if (option == 1) {
                System.out.println("\nAdd Customer \nMenu - ");

                sc.nextLine();

                System.out.print("Enter Account Name : - ");
                String name = sc.nextLine();
                accountName[size] = name;
                System.out.print("Enter Initial Balance : - ");
                double amt = sc.nextDouble();
                accountBalance[size] = amt;

                System.out.println("Account Created Successfully. \n");
                System.out.println("Acount Details. \n");
                System.out.println("Account Number - " + (size));
                System.out.println("Account Name - " + accountName[size]);
                System.out.println("Account Balance - " + accountBalance[size] + "$\n");
                System.out.println("===============================");

                size = size + 1;
            } else if (option == 2) {
                System.out.println("\nChange Account Name Menu - ");
                System.out.println("\nEnter Account Number : - ");

                // this is infact the logic of swapping
                int accountIndex = sc.nextInt();
                sc.nextLine();

                if (accountIndex > size) {
                    System.out.println("Account doesn't exist.");
                    System.out.println("Terminating...");
                } else {
                    String temp = accountName[accountIndex];
                    System.out.println("Enter New Name - ");
                    String name = sc.nextLine();
                    accountName[accountIndex] = name;
                    System.out.println("Account Name changed from " + temp + " to " + name + ". \n");
                }
            System.out.println("================================");
            } else if (option == 3) {
                System.out.println("Display Account Balance Menu - ");
                System.out.println("\n Enter Account Number - ");

                int accountIndex;
                accountIndex = sc.nextInt();

                if (accountIndex > size) {
                    System.out.println("Account doesn't exist.");
                    System.out.println("Terminating...");
                } else {
                    System.out.println(accountName[accountIndex] + " your balance is" + accountBalance[accountIndex] + "$.");

                }
            System.out.println("================================");
            } else if (option == 4) {
                System.out.println("Update Account Balance Menu - ");
                System.out.println("\n Enter Account Number - ");

                int accountIndex;
                accountIndex = sc.nextInt();

                if (accountIndex > size) {
                    System.out.println("Account doesn't exist.");
                    System.out.println("Terminating...");
                } else {
                    System.out.println("Enter Amount to be Deposited - ");
                    double amt = sc.nextDouble();

                    accountBalance[accountIndex] += amt;
                    System.out.println(accountName[accountIndex] + " your updated balance is" + accountBalance[accountIndex] + "$. \n");
                }
            System.out.println("================================");
            } else if (option == 5) {
                System.out.println("Accounts Registered - \n");
                
                for (int i = 100; i < size; i++) {
                    System.out.println("Account Number - " + i);
                    System.out.println("Account Name - " + accountName[i]);
                    System.out.println("Account Balance - " + accountBalance[i] + "$\n");
                }
            }
        }
    }
}