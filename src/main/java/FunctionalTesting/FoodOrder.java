package FunctionalTesting;
//alpha and beta testing

public class FoodOrder {

    public String placeOrder(String food, int quantity) {

        if (food == null || food.isEmpty()) {
            return "Invalid Food";
        }

        if (quantity <= 0) {
            return "Invalid Quantity";
        }

        return "Order Placed Successfully";
    }

    public static void main(String[] args) {

        FoodOrder order = new FoodOrder();

        String food = "Pizza";
        int quantity = 2;

        System.out.println("===== FOOD ORDER APPLICATION =====");
        System.out.println("Food: " + food);
        System.out.println("Quantity: " + quantity);

        String result = order.placeOrder(food, quantity);

        System.out.println("Status: " + result);
    }
}

