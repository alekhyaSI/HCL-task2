
package FunctionalTesting;
//acceptance testing

public class FeePayment {

    public String payFee(String studentId, double amount) {

        if (studentId == null || studentId.isEmpty()) {
            return "Invalid Student ID";
        }

        if (amount <= 0) {
            return "Invalid Fee Amount";
        }

        return "Payment Successful";
    }

    public static void main(String[] args) {

        FeePayment payment = new FeePayment();

        String studentId = "KL123";
        double amount = 25000;

        System.out.println("===== COLLEGE FEE PAYMENT =====");

        System.out.println("Student ID: " + studentId);

        System.out.println("Fee Amount: " + amount);

        String result = payment.payFee(studentId, amount);

        System.out.println("Payment Status: " + result);
    }
}
