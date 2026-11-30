
package FunctionalTesting;
// gui testing
public class LoginApplication {

    public String login(String username, String password) {

        if (username == null || username.isEmpty()) {
            return "Username is required";
        }

        if (password == null || password.isEmpty()) {
            return "Password is required";
        }

        if (username.equals("admin") && password.equals("1234")) {
            return "Login Successful";
        }

        return "Invalid Username or Password";
    }

    public static void main(String[] args) {

        LoginApplication app = new LoginApplication();

        String username = "admin";
        String password = "1234";

        System.out.println("===== LOGIN PAGE =====");
        System.out.println("Username: " + username);
        System.out.println("Password: ****");

        String result = app.login(username, password);

        System.out.println("Login Status: " + result);
    }
}
