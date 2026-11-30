package NonFunctionalTesting;


public class ConfigurationApplication {

    public boolean checkJavaVersion(int version) {

        if (version >= 17 && version <= 21) {
            return true;
        }

        return false;
    }

    public String checkOperatingSystem(String os) {

        if (os == null) {
            return "Unsupported OS";
        }

        if (os.equalsIgnoreCase("Windows") ||
                os.equalsIgnoreCase("Linux") ||
                os.equalsIgnoreCase("Mac")) {

            return "Supported OS";
        }

        return "Unsupported OS";
    }

    public static void main(String[] args) {

        ConfigurationApplication app =
                new ConfigurationApplication();

        System.out.println("===== CONFIGURATION TESTING =====");

        int javaVersion = 17;
        String operatingSystem = "Windows";

        System.out.println("Java Version: " + javaVersion);

        System.out.println("Java Support: "
                + app.checkJavaVersion(javaVersion));

        System.out.println("Operating System: "
                + operatingSystem);

        System.out.println("OS Status: "
                + app.checkOperatingSystem(operatingSystem));
    }
}

