import java.util.Random;
import java.util.Scanner;

public class Main
{
    static void main()
    {
        // Declare constants
        final int MAX = 100;
        final int MIN = 1;

        // Declare vars for pt 1
        Random rnd = new Random();
        int[] dataPoints = new int[MAX];
        int sum = 0;
        int avg = 0;

        // Declare vars for pt 2
        Scanner in = new Scanner(System.in);
        int userIntForNumMatches = 0;
        int numMatches = 0;
        int userIntForFirstIndex = 0;
        int firstIndex = -1;
        int minDatum = MAX;
        int maxDatum = MIN;


        // PART 1 //

        // Initialize array
        for (int i = 0; i < dataPoints.length; i++)
        {
            dataPoints[i] = rnd.nextInt(MAX) + 1;
        }

        // Display data points and calc sum
        for (int datum : dataPoints)
        {
            System.out.print(datum + " | ");
            sum += datum;
        }

        // Calc average
        avg = sum / MAX;

        // Display sum and average
        System.out.println("\n\nThe sum of all of the data points is: " + sum);
        System.out.println("The average of all of the data points is: " + avg);


        // PART 2 //

        // Ask for a value between 1 and 100 to find a match for
        userIntForNumMatches = SafeInput.getRangedInt(in, "Enter a value to find in the data points", MIN, MAX);

        // Find any matches
        for (int datum : dataPoints)
        {
            if (userIntForNumMatches == datum)
            {
                numMatches++;
            }
        }

        // Display number of matches
        System.out.println("Found " + numMatches + " instance(s) of " + userIntForNumMatches + " in the data.");

        // Get value to find the first index of
        userIntForFirstIndex = SafeInput.getRangedInt(in, "Enter a value to find the first index of in the data", MIN, MAX);

        // Find first match and store index
        for (int i = 0; i < dataPoints.length; i++)
        {
            if (dataPoints[i] == userIntForFirstIndex)
            {
                firstIndex = i;
                break;
            }
        }

        // Display index result
        if (firstIndex == -1)
        {
            System.out.println("Couldn't find any instance of " + userIntForFirstIndex + " in the data.\n");
        }
        else
        {
            System.out.println("Found " + userIntForFirstIndex + " at index " + firstIndex + ".\n");
        }

        // Find min and max data points
        for (int datum : dataPoints)
        {
            if (datum > maxDatum)
            {
                maxDatum = datum;
            }

            if (datum < minDatum)
            {
                minDatum = datum;
            }
        }

        // Display min and max data points
        System.out.println("The lowest data point is " + minDatum + " and the highest data point is " + maxDatum + ".\n");

        // Display average using method
        System.out.println("Average of dataPoints is: " + getAverage(dataPoints));
    }

    /**
     * A method to get the average of the values in an int array
     *
     * @param values An array of integers
     * @return the average of the values in values
     */
    public static double getAverage(int values[])
    {
        double sum = 0;

        for (double value : values)
        {
            sum += value;
        }

        return sum / values.length;
    }
}