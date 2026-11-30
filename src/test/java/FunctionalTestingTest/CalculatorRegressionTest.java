package FunctionalTestingTest;
//regression testing
import FunctionalTesting.Calculator;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class CalculatorRegressionTest {

    Calculator cal = new Calculator();

    // Existing functionality tests

    @Test
    public void testAddition() {
        assertEquals(cal.add(10, 5), 15);
    }

    @Test
    public void testSubtraction() {
        assertEquals(cal.subtract(10, 5), 5);
    }

    @Test
    public void testMultiplication() {
        assertEquals(cal.multiply(10, 5), 50);
    }

    // Test for newly added feature

    @Test
    public void testDiscount() {
        assertEquals(cal.calculateDiscount(1000, 10), 900.0);
    }
}
