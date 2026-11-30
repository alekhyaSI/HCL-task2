package FunctionalTestingTest;

import FunctionalTesting.BankApplication;
import org.testng.IDynamicGraph;
import org.testng.annotations.Test;

import static junit.framework.Assert.*;

//System Testing
public class BankApplicationTest {
    @Test
    public void testCompleteBankingflow(){
        BankApplication bank=new BankApplication();

        assertEquals(bank.checkBalance(),1000.0);

        bank.deposit(500);

        assertEquals(bank.checkBalance(),1500.0);

        boolean status =bank.withdraw(300);

        assertTrue(status);

        assertEquals(bank.checkBalance(),1200.0);
    }
    @Test
    public void testInsufficientBalance(){
        BankApplication bank=new BankApplication();
        boolean status=bank.withdraw(2000);
        assertFalse(status);
        assertEquals(bank.checkBalance(),1000.0);

    }
}
