/* Q: Sort the given array in increasing order using Bubble Sort.
   Example: arr[] = [5, 1, 4, 2] -> Output: [1, 2, 4, 5]
   Time: O(n) best, O(n^2) worst | Space: O(1) */

package Arrays.Sorting;

import java.util.Scanner;

public class BubbleSort {

    // Take array input from the user and return it
    public static int[] input(Scanner sc) {
        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter the elements of array : ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt(); // Store each element in the array
        }
        return arr;
    }

    // Print all elements of the array in one line
    public static void print(int[] arr) {
        for (int ele : arr) {
            System.out.print(ele + " ");
        }
    }

    // Bubble Sort: in every pass the largest element bubbles to the end.
    // If no swap happens in a pass, the array is already sorted.
    public static int[] sort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) { // One pass
            int swap = 0; // Count swaps in this pass
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) { // Bigger element should go right
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swap++;
                }
            }
            if (swap == 0)
                break; // No swap means array is sorted
        }
        return arr;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = input(sc);
        System.out.print("Input Array : ");
        print(arr);
        sort(arr);
        System.out.print("\nSorted Array : ");
        print(arr);
    }
}