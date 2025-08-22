package org.fincalc;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FinancialCalculatorServicesTest {

    long[] sums = {
            8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18
    };

    
    FinancialCalculatorServices services = new FinancialCalculatorServices();

    @Test
    public void testAllAmounts() {

        int exp = 180;
        int act = services.findAmountAllMonths( sums );

        Assertions.assertEquals( exp, act );
    }

    @Test
    public void testAverageAmount() {

        int exp = 15;
        int act = services.findAverageAmount( sums );

        Assertions.assertEquals( exp, act );
    }

    @Test
    public void testMonthMaxSails() {

        int exp = 8;
        int act = services.findMonthMaxSails( sums );

        Assertions.assertEquals( exp, act );
    }

    @Test
    public void testMonthMinSails() {

        int exp = 9;
        int act = services.findMonthMinSails( sums );

        Assertions.assertEquals( exp, act );
    }

    @Test
    public void testAverageMonthMin() {

        int exp = 5;
        int act = services.findAverageMonthMin( sums );

        Assertions.assertEquals( exp, act );
    }

    @Test
    public void testAverageMonthMax() {

        int exp = 5;
        int act = services.findAverageMonthMin( sums );

        Assertions.assertEquals( exp, act );
    }

}
