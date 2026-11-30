package NonFunctionalTesting;

public class StressApplication {

    private int balance = 100000;

    public synchronized boolean withdraw(int amount) {

        if (amount > 0 && amount <= balance) {

            balance = balance - amount;

            return true;
        }

        return false;
    }

    public int getBalance() {
        return balance;
    }

    public static void main(String[] args) {

        StressApplication bank = new StressApplication();

        System.out.println("===== STRESS TESTING =====");

        System.out.println("Initial Balance: "
                + bank.getBalance());

        int totalRequests = 10;
        int successfulRequests = 0;

        for (int i = 1; i <= totalRequests; i++) {

            boolean result = bank.withdraw(100);

            if (result) {
                successfulRequests++;
            }
        }

        System.out.println("Total Requests: " + totalRequests);

        System.out.println("Successful Requests: "
                + successfulRequests);

        System.out.println("Final Balance: "
                + bank.getBalance());
    }
}

