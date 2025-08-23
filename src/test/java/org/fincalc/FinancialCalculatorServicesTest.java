package org.fincalc;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FinancialCalculatorServicesTest {


    @Test
    public void testAllAmounts() {
        long[] sums = {
                8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18
        };


        FinancialCalculatorServices services = new FinancialCalculatorServices();

        long exp = 180;
        long act = services.findAmountAllMonths( sums );

        Assertions.assertEquals( exp, act );
    }

    @Test
    public void testAverageAmount() {
        long[] sums = {
                8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18
        };


        FinancialCalculatorServices services = new FinancialCalculatorServices();

        long exp = 15;
        long act = services.findAverageAmount( sums );

        Assertions.assertEquals( exp, act );
    }

    @Test
    public void testMonthMaxSails() {
        long[] sums = {
                8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18
        };


        FinancialCalculatorServices services = new FinancialCalculatorServices();

        int exp = 8;
        int act = services.findMonthMaxSails( sums );

        Assertions.assertEquals( exp, act );
    }

    @Test
    public void testMonthMinSails() {
        long[] sums = {
                8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18
        };


        FinancialCalculatorServices services = new FinancialCalculatorServices();

        int exp = 9;
        int act = services.findMonthMinSails( sums );

        Assertions.assertEquals( exp, act );
    }

    @Test
    public void testAverageMonthMin() {
        long[] sums = {
                8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18
        };


        FinancialCalculatorServices services = new FinancialCalculatorServices();

        int exp = 5;
        int act = services.findAverageMonthMin( sums );

        Assertions.assertEquals( exp, act );
    }

    @Test
    public void testAverageMonthMax() {
        long[] sums = {
                8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18
        };


        FinancialCalculatorServices services = new FinancialCalculatorServices();

        int exp = 5;
        int act = services.findAverageMonthMin( sums );

        Assertions.assertEquals( exp, act );
    }

}
