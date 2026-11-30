package FunctionalTesting;
//System Testing
public class BankApplication {
    private double balance=1000;

    public void deposit(double amount){
        if(amount>0){
            balance=balance+amount;
            System.out.println("Amount deposited: "+amount);
        }
    }
    public boolean withdraw(double amount){
        if(amount>0 && amount<=balance){
            balance=balance-amount;
            System.out.println("Amount withdrawn: "+amount);
            return true;
        }
        System.out.println("Insufficient balance");
        return false;
    }

    public double checkBalance(){
        return balance;
    }

}
