package FunctionalTesting;
//calculater app
import java.util.Scanner;
public class UnitTesting {
    public int add(int a,int b){
        return a+b;
    }
    public int sub(int a,int b){
        return a-b;
    }
    public int mul(int a, int b){
        return a*b;
    }
    public double div(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return (double) a / b;
    }
        public static void main (String[] args){
            Scanner p=new Scanner(System.in);
            UnitTesting cal=new  UnitTesting();
            System.out.println("========SIMPLE CALCULATOR======");
            System.out.println("Enter first number");
            int a=p.nextInt();
            System.out.println("Enter second number");
            int b=p.nextInt();
            System.out.println("1.Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");

            System.out.print("Enter your choice: ");
            int choice=p.nextInt();

            switch (choice){
                case 1:
                    System.out.println("Result: " + cal.add(a,b));
                    break;
                case 2:
                    System.out.println("Result: " + cal.sub(a,b));
                    break;
                case 3:
                    System.out.println("Result: " + cal.mul(a,b));
                    break;
                case 4:
                    try {
                        System.out.println("Result: " + cal.div(a, b));
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }


}



