package utils;

/**
 * Utility class containing generic methods.
 */
public class GenericUtils {

    /**
     * Reverses the order of elements in the given array.
     * The operation is done in-place (no new array is created).
     *
     * @param array the array to reverse
     * @param <T> the type of elements in the array
     */
    public static <T> void reverse(T[] array) {

        int left = 0;
        int right = array.length - 1;

        // Swap elements until the middle is reached
        while (left < right) {

            T temp = array[left];
            array[left] = array[right];
            array[right] = temp;

            left++;
            right--;
        }
    }
    /**
     * Calculates the sum of all values in an array.
     * Only Number types are allowed.
     *
     * @param array array containing numbers
     * @param <T> subclass of Number
     * @return sum of all numbers as double
     */
    public static <T extends Number> double sum(T[] array) {

        double total = 0;

        for (T value : array) {

            total += value.doubleValue();
        }

        return total;
    }
}