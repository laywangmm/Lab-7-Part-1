import java.util.Arrays;

/**
 * performs several basic operations on an integer array
 * the array is initialized to {7, 8, 8, 3, 4, 9, 8, 7}.
 * 
 * @author Layipaun Wang
 * @version v1.0
 * @since 11-7-25
 */
public class ArrayMethods {
    private int[] myArray = {7, 8, 8, 3, 4, 9, 8, 7};

    /**
     * Returns the number of values that are in the array
     * Uses an enhanced for loop with an accumulator
     * 
     * @return number of elements in myArray
     */
    public int count() {
        int counter = 0;
        for (int ignored : myArray) {
            counter++;
        }
        return counter;
    }

    /**
     * Returns the sum of all values in the array
     * 
     * @return sum of elements in myArray
     */
    public int sum() {
        int total = 0;
        for (int val : myArray) {
            total += val;
        }
        return total;
    }

    /**
     * Returns the average of all array values as a double
     * 
     * @return average value of elements in myArray
     */
    public double average() {
        return (double) sum() / count();
    }

    /**
     * Finds and returns the largest integer in the array
     * 
     * @return maximum integer in myArray
     */
    public int findMax() {
        int max = myArray[0];
        for (int val : myArray) {
            if (val > max) {
                max = val;
            }
        }
        return max;
    }

    /**
     * Finds and returns the index of the largest integer in the array
     * 
     * @return index of the maximum value in myArray
     */
    public int findIndexOfMax() {
        int index = 0;
        for (int i = 1; i < myArray.length; i++) {
            if (myArray[i] > myArray[index]) {
                index = i;
            }
        }
        return index;
    }

    /**
     * Prints the given integer array formatted with commas
     * 
     * @param inArray integer array to print
     */
    public void print(int[] inArray) {
        System.out.print("{");
        int i;
        for (i = 0; i < inArray.length - 1; i++) {
            System.out.print(inArray[i] + ", ");
        }
        if (inArray.length > 0) {
            System.out.print(inArray[i]);
        }
        System.out.println("}");
    }
    /** Returns the index of the rightmost key,
     * or -1 if they key is not found.
     * @param key value to search for
     * @return rightmost index of key, -1
     */
    public int findLast(int key) {
        for (int i = myArray.length - 1; i >= 0; i--) {
            if (myArray[i] == key)
            return i;
        }
        return -1;
    }
    /**
     * Returns an array of all indices where the key occurs.
     * If the key is not found, returns an empty array of length 0.
     * @param key value to search for
     * @return array of indices containing the key
     */
    public int[] findAll(int key) {
        int count = 0;
        for (int v : myArray) if (v == key) count++;

        int[] indices = new int[count];
        int j = 0;
        for (int i = 0; i < myArray.length; i++) {
            if (myArray[i] == key) indices[j++] = i;
        }
        return indices;
    }

    /** Returns the original array. */
    public int[] getArray() {
        return myArray;
    }

    /** Returns a copy of the array using Arrays.copyOf(). */
    public int[] copyArray() {
        return Arrays.copyOf(myArray, myArray.length);
    }

    /**
     * Reverses the contents of the given array in place.
     * @param inArray array to reverse
     * @return the same array reference, now reversed
     */
    public int[] reverseArray(int[] inArray) {
        int left = 0, right = inArray.length - 1;
        while (left < right) {
            int temp = inArray[left];
            inArray[left] = inArray[right];
            inArray[right] = temp;
            left++;
            right--;
        }
        return inArray;
    }
}