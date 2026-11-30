package FunctionalTesting;
//Integratig testing
public class OrderService {

    PaymentService pay=new PaymentService();
    public String placeOrder(double amount){
        boolean status= pay.makePayment(amount);

        if(status){
            return "Order Confirmed";
        }
        else{
            return "Order Failed";
        }
    }
}
