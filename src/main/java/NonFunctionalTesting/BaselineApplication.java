package NonFunctionalTesting;




public class BaselineApplication {

    public long calculateExecutionTime() {

        long startTime = System.currentTimeMillis();

        // Sample operation
        for (int i = 0; i < 1000000; i++) {
            int result = i * 2;
        }

        long endTime = System.currentTimeMillis();

        return endTime - startTime;
    }

    public static void main(String[] args) {

        BaselineApplication app = new BaselineApplication();

        System.out.println("===== BASELINE TESTING =====");

        long executionTime = app.calculateExecutionTime();

        System.out.println("Execution Time: "
                + executionTime + " milliseconds");
    }
}

