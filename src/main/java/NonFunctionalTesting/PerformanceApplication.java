package NonFunctionalTesting;




public class PerformanceApplication {

    public String searchStudent(int studentId) {

        if (studentId == 101) {
            return "Student Found";
        }

        return "Student Not Found";
    }

    public static void main(String[] args) {

        PerformanceApplication app =
                new PerformanceApplication();

        long startTime = System.currentTimeMillis();

        String result = app.searchStudent(101);

        long endTime = System.currentTimeMillis();

        long responseTime = endTime - startTime;

        System.out.println("===== PERFORMANCE TESTING =====");

        System.out.println("Search Result: " + result);

        System.out.println("Response Time: "
                + responseTime + " milliseconds");
    }
}

