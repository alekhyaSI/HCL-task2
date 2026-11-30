package NonFunctionalTesting;


public class LoadApplication {

    public boolean login(String username, String password) {

        if (username.equals("admin") &&
                password.equals("1234")) {

            return true;
        }

        return false;
    }

    public static void main(String[] args) {

        LoadApplication app = new LoadApplication();

        int totalRequests = 5;

        System.out.println("===== LOAD TESTING =====");

        long startTime = System.currentTimeMillis();

        for (int i = 1; i <= totalRequests; i++) {

            boolean result = app.login("admin", "1234");

            System.out.println("Request " + i
                    + ": " + result);
        }

        long endTime = System.currentTimeMillis();

        System.out.println("Total Requests: " + totalRequests);

        System.out.println("Total Execution Time: "
                + (endTime - startTime) + " milliseconds");
    }
}

