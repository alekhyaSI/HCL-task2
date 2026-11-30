package FunctionalTesting;
//integrating testing
public class PaymentService {
    public boolean makePayment(double amount){
        if(amount>0){
            System.out.println("Payment successful: "+ amount);
            return true;
        }
        System.out.println("Payment failed");
        return false;
    }
}
