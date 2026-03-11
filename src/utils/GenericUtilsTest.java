package utils;

/**
 * Test class for the GenericUtils methods.
 */
public class GenericUtilsTest {

    public static void main(String[] args) {

        // Test reverse with strings
        String[] words = {"Java", "Generic", "Utils", "Test"};

        System.out.println("Original string array:");

        for (String word : words) {
            System.out.print(word + " ");
        }

        // Reverse the array
        GenericUtils.reverse(words);

        System.out.println("\nReversed string array:");

        for (String word : words) {
            System.out.print(word + " ");
        }

        // Test reverse with integers
        Integer[] numbers = {1, 2, 3, 4, 5};

        System.out.println("\n\nOriginal number array:");

        for (Integer number : numbers) {
            System.out.print(number + " ");
        }

        GenericUtils.reverse(numbers);

        System.out.println("\nReversed number array:");

        for (Integer number : numbers) {
            System.out.print(number + " ");
        }

        // Test sum method
        Double[] values = {10.5, 20.3, 5.2};

        double result = GenericUtils.sum(values);

        System.out.println("\n\nSum of values: " + result);
    }
}