/* Q: Given an array, find and print the maximum element.
   Example: arr = [3, 7, 1, 9, 4] -> Output: 9 */

package Arrays.Basics;

import java.util.Scanner;

public class MaximumElementOfArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.print("Enter the elements of array : ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int max = arr[0];
        System.out.print("The elements of array are : ");
        for (int i = 1; i < n; i++) {
           if(arr[i]>max) 
            max=arr[i];
        }
        System.out.print("\nMaximum element of array is :- " + max);
    }
}
