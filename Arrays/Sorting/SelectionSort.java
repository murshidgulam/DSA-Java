/* Q: Sort the given array in increasing order using Selection Sort.
   Example: arr[] = [5, 1, 4, 2] -> Output: [1, 2, 4, 5]
   Time: O(n^2) | Space: O(1) */

package Arrays.Sorting;

import java.util.Scanner;

public class SelectionSort {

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

    // Selection Sort: in every pass find the smallest element
    // in the remaining array and swap it to its correct position.
    public static int[] sort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) { // Fix position i
            int minVal = arr[i]; // Assume arr[i] is the smallest
            int minIndex = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < minVal) { // Found a smaller element
                    minVal = arr[j];
                    minIndex = j;
                }
            }

            // Swap the smallest element to position i
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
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