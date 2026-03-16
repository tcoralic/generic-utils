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

        int left = 0; // pointer at the start of the array
        int right = array.length - 1; // pointer at the end of the array

        // loop and swap until the two pointers meet in the middle
        while (left < right) {

            T temp = array[left]; // temporarily store the element at the left pointer
            array[left] = array[right]; // element at the right -> left position
            array[right] = temp; // stored element to the right position

            left++; // move left pointer one step to the right
            right--; // move the right pointer one step to the left
        }
    }
    /**
     * Calculates the sum of all values in an array.
     * Only Number types are allowed.
     *
     * @param array array containing numbers
     * @param <T> subclass of Number
     */
    public static <T extends Number> double sum(T[] array) {

        double total = 0; // initialise total sum to 0

        for (T value : array) { // loop over each element in the array

            total += value.doubleValue(); // convert the number to double and add it to total
        }

        return total; // return the final sum
    }
}