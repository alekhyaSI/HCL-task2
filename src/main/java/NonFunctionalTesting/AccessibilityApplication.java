package NonFunctionalTesting;


public class AccessibilityApplication {

    public boolean checkAltText(String altText) {

        return altText != null && !altText.isEmpty();
    }

    public boolean checkButtonLabel(String label) {

        return label != null && !label.isEmpty();
    }

    public boolean checkColorContrast(double ratio) {

        return ratio >= 4.5;
    }

    public static void main(String[] args) {

        AccessibilityApplication app =
                new AccessibilityApplication();

        System.out.println("===== ACCESSIBILITY TESTING =====");

        System.out.println("Image Alt Text: "
                + app.checkAltText("College Logo"));

        System.out.println("Button Label: "
                + app.checkButtonLabel("Submit"));

        System.out.println("Color Contrast: "
                + app.checkColorContrast(4.8));
    }
}

