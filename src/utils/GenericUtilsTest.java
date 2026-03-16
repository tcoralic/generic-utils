package utils;

/**
 * Test class for the GenericUtils methods.
 */
public class GenericUtilsTest {

    public static void main(String[] args) {

        // Test reverse with strings
        String[] words = {"Ziggy", "Teki", "Manci", "Java"};

        System.out.println("Original string array:");

        // print each element of the array
        for (String word : words) {
            System.out.print(word + " "); // prints words separated by space
        }

        // Reverse the array
        GenericUtils.reverse(words);

        System.out.println("\nReversed string array:");

        //print the reversed array
        for (String word : words) {
            System.out.print(word + " ");
        }

        // create an array of integers
        Integer[] numbers = {28, 9, 10, 67, 89};

        System.out.println("\n\nOriginal number array:");

        //print the original numbers
        for (Integer number : numbers) {
            System.out.print(number + " "); // prints the numbers separated by space
        }

        // reverse the integer array in place using generic utils
        GenericUtils.reverse(numbers);

        System.out.println("\nReversed number array:");

        // print the reversed numbers
        for (Integer number : numbers) {
            System.out.print(number + " ");
        }

        // Test sum method
        // create an array of doubles
        Double[] values = {90.3, 12.3, 8.2};

        // calculate the sum of the array using generic utils
        double result = GenericUtils.sum(values);

        //print the result of the sum
        System.out.println("\n\nSum of values: " + result);
    }
}