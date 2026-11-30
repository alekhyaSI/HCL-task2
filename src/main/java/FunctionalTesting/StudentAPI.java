
package FunctionalTesting;
//api testing
public class StudentAPI {

    public String getStudent(int id) {

        if (id == 101) {
            return "Student Name: Alekhya";
        }

        return "Student Not Found";
    }

    public String createStudent(String name) {

        if (name == null || name.isEmpty()) {
            return "Invalid Student Name";
        }

        return "Student Created Successfully";
    }

    public static void main(String[] args) {

        StudentAPI api = new StudentAPI();

        System.out.println("===== STUDENT API =====");

        // GET request simulation
        String getResponse = api.getStudent(101);
        System.out.println("GET Response: " + getResponse);

        // POST request simulation
        String postResponse = api.createStudent("Rahul");
        System.out.println("POST Response: " + postResponse);
    }
}
