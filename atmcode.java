import java.util.*;
import java.util.Random;

class atmproject {

    Scanner sc = new Scanner(System.in);
    Random r = new Random();

    HashMap<String, String> collectionn = new HashMap<>();
    HashMap<String, Long> amountt = new HashMap<>();
    HashMap<String, ArrayList<String>> history = new HashMap<>();

    void display() {

        // Existing accounts
        collectionn.put("12345678901", "1570");
        collectionn.put("12345678902", "3825");
        collectionn.put("12345678903", "2746");
        collectionn.put("12345678904", "1927");
        collectionn.put("12345678905", "3047");

        amountt.put("12345678901", 7000L);
        amountt.put("12345678902", 5000L);
        amountt.put("12345678903", 3000L);
        amountt.put("12345678904", 10000L);
        amountt.put("12345678905", 30000L);

        for (String acc : collectionn.keySet()) {
            history.put(acc, new ArrayList<>());
        }

        System.out.println("---------- ATM ----------");
        System.out.println("1. Create Account");
        System.out.println("2. Continue with Existing Account");
        System.out.println("Enter your choice:");

        String choice = sc.next();

        if (!choice.equals("1") && !choice.equals("2")) {
            throw new InputMismatchException("Choice must be 1 or 2");
        }

        if (choice.equals("1")) {
            createAccount();
        } else {
            existingAccount();
        }
    }

    // CREATE ACCOUNT

    void createAccount() {

        System.out.println("---------- CREATE ACCOUNT ----------");

        String accntnummm;

        do {
            accntnummm = String.valueOf(
                10000000000L + r.nextInt(900000000)
            );
        } while (collectionn.containsKey(accntnummm));

        System.out.println("Your Account Number is:");
        System.out.println(accntnummm);

        boolean verified = false;

        for (int i = 1; i <= 3; i++) {

            System.out.println("Enter 4 digit PIN:");
            String pinn = sc.next();

            if (pinn.matches("\\d{4}")) {

                System.out.println("PIN Verified");
                System.out.println("Thank You!");

                collectionn.put(accntnummm, pinn);
                amountt.put(accntnummm, 0L);
                history.put(accntnummm, new ArrayList<>());

                verified = true;
                break;
            } else {
                System.out.println("PIN should contain 4 numbers. Try again!");

                if (i == 3) {
                    System.out.println("Try some other time");
                }
            }
        }

        if (verified) {
            atmoperation(accntnummm);
        }
    }

    // EXISTING ACCOUNT

    void existingAccount() {

        System.out.println("----- CONTINUE WITH EXISTING ACCOUNT -----");

        String acctnummm = "";
        boolean verified = false;

        for (int i = 1; i <= 3; i++) {

            System.out.println("Enter Account Number:");
            acctnummm = sc.next();

            if (collectionn.containsKey(acctnummm)) {
                System.out.println("Account Number Verified");
                verified = true;
                break;
            } else {
                System.out.println("Account Number Invalid");

                if (i == 3) {
                    System.out.println("Account Number doesn't exist. Try later");
                }
            }
        }

        if (!verified) {
            return;
        }

        String savedPin = collectionn.get(acctnummm);
        boolean pinVerified = false;

        for (int i = 1; i <= 3; i++) {

            System.out.println("Enter PIN:");
            String pinnnn = sc.next();

            if (savedPin.equals(pinnnn)) {

                System.out.println("PIN Verified");
                pinVerified = true;
                break;

            } else {

                System.out.println("Invalid PIN");
                System.out.println("Try Again!");

                if (i == 3) {
                    System.out.println("Card Blocked!");
                }
            }
        }

        if (pinVerified) {
            atmoperation(acctnummm);
        }
    }

    // ATM OPERATIONS

    void atmoperation(String acctnummm) {

        int number;

        do {

            System.out.println("\n---------- ATM OPERATIONS ----------");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Transfer Money");
            System.out.println("4. Mini Statement");
            System.out.println("5. Exit");

            System.out.println("Enter a number:");
            number = sc.nextInt();

            switch (number) {

                // CHECK BALANCE

                case 1:

                    System.out.println("Your Account Number: " + acctnummm);
                    System.out.println("Your Balance is: " + amountt.get(acctnummm));
                    break;

                // DEPOSIT MONEY

                case 2:

                    System.out.println("Deposit Money");
                    System.out.println("Enter money:");

                    long mon = sc.nextLong();

                    if (mon <= 0) {
                        System.out.println("Enter a valid amount");
                        break;
                    }

                    long money = amountt.get(acctnummm);
                    long newMoney = money + mon;

                    amountt.put(acctnummm, newMoney);

                    history.get(acctnummm).add(
                        "Deposited Amount: " + mon
                    );

                    System.out.println("Money Deposited Successfully!");
                    System.out.println("Available Balance: " + newMoney);
                    break;

                // TRANSFER MONEY

                case 3:

                    System.out.println("Transfer Money");
                    System.out.println("Enter Money:");

                    long transferMoney = sc.nextLong();

                    if (transferMoney <= 0) {
                        System.out.println("Enter a valid amount");
                        break;
                    }

                    long senderBalance = amountt.get(acctnummm);

                    if (transferMoney > senderBalance) {
                        System.out.println("Transaction Failed. Insufficient Amount");
                        break;
                    }

                    System.out.println("Enter Account Number You Want To Transfer:");

                    boolean receiverVerified = false;
                    String receiverAccount = "";

                    for (int i = 1; i <= 3; i++) {

                        receiverAccount = sc.next();

                        if (acctnummm.equals(receiverAccount)) {

                            System.out.println("Cannot transfer to same account");

                        } else if (collectionn.containsKey(receiverAccount)) {

                            System.out.println("Account Number Verified");
                            receiverVerified = true;
                            break;

                        } else {

                            System.out.println("Account Number is Invalid");
                            System.out.println("Try Again!");
                        }
                    }

                    if (receiverVerified) {

                        // Deduct only after receiver verification

                        amountt.put(
                            acctnummm,
                            senderBalance - transferMoney
                        );

                        long receiverBalance = amountt.get(receiverAccount);

                        amountt.put(
                            receiverAccount,
                            receiverBalance + transferMoney
                        );

                        history.get(acctnummm).add(
                            "Transferred Amount: " + transferMoney
                            + " To: " + receiverAccount
                        );

                        history.get(receiverAccount).add(
                            "Received Amount: " + transferMoney
                            + " From: " + acctnummm
                        );

                        System.out.println("Money Transferred Successfully!");
                    }

                    break;

                // MINI STATEMENT

                case 4:

                    System.out.println("----- MINI STATEMENT -----");

                    System.out.println("Account Number: " + acctnummm);
                    System.out.println("Your Balance is: " + amountt.get(acctnummm));

                    System.out.println("Your Transactions:");

                    ArrayList<String> transfer = history.get(acctnummm);

                    if (transfer.isEmpty()) {

                        System.out.println("No Transactions");

                    } else {

                        for (int i = 0; i < transfer.size(); i++) {
                            System.out.println(transfer.get(i));
                        }
                    }

                    break;

                // EXIT

                case 5:

                    System.out.println("Thank You!");
                    break;

                default:

                    System.out.println("Invalid Choice");
            }

        } while (number != 5);
    }
}

class atmcode {

    public static void main(String args[]) {

        atmproject obj = new atmproject();
        obj.display();

    }
}
