
package FunctionalTesting;
//data integrity testing
public class StudentManagement {

    private int studentId;
    private String studentName;
    private double fee;

    public StudentManagement(int id, String name, double fee) {
        this.studentId = id;
        this.studentName = name;
        this.fee = fee;
    }

    public void updateName(String name) {
        if (name != null && !name.isEmpty()) {
            studentName = name;
        }
    }

    public void updateFee(double amount) {
        if (amount > 0) {
            fee = amount;
        }
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public double getFee() {
        return fee;
    }

    public static void main(String[] args) {

        StudentManagement student =
                new StudentManagement(101, "Alekhya", 25000);

        System.out.println("===== STUDENT DETAILS =====");

        System.out.println("Student ID: " + student.getStudentId());
        System.out.println("Name: " + student.getStudentName());
        System.out.println("Fee: " + student.getFee());

        student.updateFee(30000);

        System.out.println("\n===== UPDATED DETAILS =====");

        System.out.println("Student ID: " + student.getStudentId());
        System.out.println("Name: " + student.getStudentName());
        System.out.println("Fee: " + student.getFee());
    }
}
