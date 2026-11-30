package NonFunctionalTesting;


public class SecurityApplication {

    private String correctUsername = "admin";
    private String correctPassword = "Secure123";

    public boolean login(String username, String password) {

        if (username == null || password == null) {
            return false;
        }

        if (username.equals(correctUsername) &&
                password.equals(correctPassword)) {

            return true;
        }

        return false;
    }

    public String accessAccount(boolean isLoggedIn) {

        if (isLoggedIn) {
            return "Account Access Granted";
        }

        return "Unauthorized Access Denied";
    }

    public static void main(String[] args) {

        SecurityApplication app = new SecurityApplication();

        System.out.println("===== BANKING SECURITY =====");

        boolean loginStatus =
                app.login("admin", "Secure123");

        System.out.println("Login Status: " + loginStatus);

        System.out.println("Account Status: "
                + app.accessAccount(loginStatus));
    }
}


