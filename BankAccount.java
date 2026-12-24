import java.util.Scanner;

class BankAccount {
    int balance = 1000;

    void deposit(int amount) {
        balance = balance + amount;
        System.out.println("Amount deposited");
    }

    void withdraw(int amount) {
        balance = balance - amount;
        System.out.println("Amount withdrawn");
    }

    void display() {
        System.out.println("Balance = " + balance);
    }
}

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BankAccount obj = new BankAccount();

        int choice, amount;

        do {
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    amount = sc.nextInt();
                    obj.deposit(amount);
                    break;

                case 2:
                    amount = sc.nextInt();
                    obj.withdraw(amount);
                    break;

                case 3:
                    obj.display();
                    break;

                case 4:
                    System.out.println("Exit");
                    break;
            }

        } while (choice != 4);
    }
}