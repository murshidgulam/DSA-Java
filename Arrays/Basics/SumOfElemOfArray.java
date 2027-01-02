/* Q: Given an array, print its elements and find the sum of all elements.
   Example: arr = [1, 2, 3, 4] -> Output: Sum = 10 */

package Arrays.Basics;

import java.util.Scanner;

public class SumOfElemOfArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.print("Enter the elements of array : ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int sum = 0;
        System.out.print("The elements of array are : ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + ", ");
            sum+=arr[i];
        }
        System.out.print("\nSum of the ements of array is :- " + sum);
    }

    
}
