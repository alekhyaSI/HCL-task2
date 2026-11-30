
package FunctionalTestingTest;

import FunctionalTesting.UnitTesting;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class UnitTestingTest {

    UnitTesting calculator = new UnitTesting();

    @Test
    public void testAddition() {
        assertEquals(calculator.add(10, 5), 15);
    }

    @Test
    public void testSubtraction() {
        assertEquals(calculator.sub(10, 5), 5);
    }

    @Test
    public void testMultiplication() {
        assertEquals(calculator.mul(10, 5), 50);
    }

    @Test
    public void testDivision() {
        assertEquals(calculator.div(10, 5), 2.0);
    }

    @Test
    public void testDivisionByZero() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.div(10, 0));
    }
}
