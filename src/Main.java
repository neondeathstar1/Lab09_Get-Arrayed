import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int[] dataPoints = new int[100];
        Random rnd = new Random();

        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rnd.nextInt(100) + 1;
        }

        System.out.println("The values stored in the array dataPoints are:");
        for (int i = 0; i < dataPoints.length; i++) {
            System.out.print(dataPoints[i] + " | ");
        }
        System.out.println();

        int sum = 0;
        for (int i = 0; i < dataPoints.length; i++) {
            sum += dataPoints[i];
        }

        double average = (double) sum / dataPoints.length;

        System.out.println("The sum of the values in the array dataPoints is: " + sum + ".");
        System.out.println("The average of the values in the array dataPoints is: " + average + ".");

        Scanner in = new Scanner(System.in);

        int userValue;
        do {
            System.out.print("Please enter an integer value between 1 and 100: ");
            userValue = in.nextInt();
            if (userValue < 1 || userValue > 100) {
                System.out.println("That value is out of range. Try again.");
            }
        } while (userValue < 1 || userValue > 100);

        System.out.println("You entered the valid value: " + userValue + ".");

        int count = 0;
        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == userValue) {
                count++;
            }
        }

        System.out.println("The value " + userValue + " was found " + count +
                " time(s) in the array dataPoints.");

        int searchValue;
        do {
            System.out.print("Please enter another integer value between 1 and 100 to search for: ");
            searchValue = in.nextInt();
            if (searchValue < 1 || searchValue > 100) {
                System.out.println("That value is out of range. Try again.");
            }
        } while (searchValue < 1 || searchValue > 100);

        int position = -1;
        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == searchValue) {
                position = i;
                break;
            }
        }

        if (position != -1) {
            System.out.println("The value " + searchValue +
                    " was found at array index " + position + ".");
        } else {
            System.out.println("The value " + searchValue +
                    " was not found in the array dataPoints.");
        }

        int min = dataPoints[0];
        int max = dataPoints[0];

        for (int i = 1; i < dataPoints.length; i++) {
            if (dataPoints[i] < min) {
                min = dataPoints[i];
            }
            if (dataPoints[i] > max) {
                max = dataPoints[i];
            }
        }

        System.out.println("The minimum value in the array dataPoints is: " + min + ".");
        System.out.println("The maximum value in the array dataPoints is: " + max + ".");

        System.out.println("Average of dataPoints is: " + getAverage(dataPoints));
    }

    public static double getAverage(int values[]) {
        double sum = 0.0;
        for (int i = 0; i < values.length; i++) {
            sum += values[i];
        }
        return sum / values.length;
    }
}