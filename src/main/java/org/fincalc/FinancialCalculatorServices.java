package org.fincalc;

public class FinancialCalculatorServices {

    public long findAmountAllMonths( long[] amounts ) {
         long sum = 0;

         for ( long t : amounts ) {
              sum += t;
         }

         return sum;
    }

    public long findAverageAmount( long[] amounts ) {

        return findAmountAllMonths( amounts ) / amounts.length;
    }

    public int findMonthMaxSails( long[] amounts ) {

        int monthMaxSail = 0;

        for ( int i = 0; i < amounts.length; i++ ) {

            if ( amounts[i] >= amounts[monthMaxSail] ) {
                monthMaxSail = i;
            }
        }

        return monthMaxSail+1;

    }

    public int findMonthMinSails( long[] amounts ) {

        int monthMinSail = 0;

        for ( int i = 0; i < amounts.length; i++ ) {

            if ( amounts[i] <= amounts[monthMinSail] ) {
                monthMinSail = i;
            }
        }

        return monthMinSail+1;

    }

    public int findAverageMonthMin( long[] amounts ) {

        int AverageMonthMinCount = 0;
        long averageAmount = findAverageAmount( amounts );

        for ( int i = 0; i< amounts.length; i++ ) {

            if ( amounts[i] < averageAmount ) {
                AverageMonthMinCount++;
            }

        }

        return AverageMonthMinCount;

    }

    public int findAverageMonthMax( long[] amounts ) {

        int AverageMonthMaxCount = 0;
        long averageAmount = findAverageAmount( amounts );

        for ( int i = 0; i< amounts.length; i++ ) {

            if ( amounts[i] > averageAmount ) {
                AverageMonthMaxCount++;
            }

        }

        return AverageMonthMaxCount;

    }

}
