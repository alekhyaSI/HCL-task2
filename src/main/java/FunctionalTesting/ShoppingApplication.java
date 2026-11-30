
package FunctionalTesting;
//smoke testing
public class ShoppingApplication {

    public boolean applicationLaunch() {
        return true;
    }

    public String login(String username, String password) {

        if (username.equals("admin") &&
                password.equals("1234")) {

            return "Login Successful";
        }

        return "Login Failed";
    }

    public boolean searchProduct(String product) {
        return product != null && !product.isEmpty();
    }

    public boolean addToCart(int quantity) {
        return quantity > 0;
    }

    public static void main(String[] args) {

        ShoppingApplication app = new ShoppingApplication();

        System.out.println("===== SHOPPING APPLICATION =====");

        System.out.println("Application Launch: "
                + app.applicationLaunch());

        System.out.println("Login: "
                + app.login("admin", "1234"));

        System.out.println("Product Search: "
                + app.searchProduct("Laptop"));

        System.out.println("Add to Cart: "
                + app.addToCart(1));
    }
}
