/* Q: Check if the given array arr[] is sorted in non-decreasing order.
   Return true if it is sorted, otherwise return false.
   Example: arr[] = [10, 20, 30, 40, 50] -> Output: true */
package Arrays.Sorting;

import java.util.Scanner;

public class CheckForSortedArray {
    public static boolean isSorted(Scanner sc) {

        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        // Take array input
        System.out.print("Enter the elements of array : ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Check if array is Sorted
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean result = isSorted(sc);
        if (result)
            System.out.println(result + " : The Array is Sorted");
        else
            System.out.println(result + " : The Array is Not Sorted");
    }

}
