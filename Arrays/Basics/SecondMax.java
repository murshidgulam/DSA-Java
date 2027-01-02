/* Q: Given an array, find the maximum and the second maximum element.
   Example: arr = [3, 7, 1, 9, 4] -> Max: 9, Second Max: 7 */

package Arrays.Basics;

import java.util.Scanner;

public class SecondMax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.print("Enter the elements of array : ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int max = Integer.MIN_VALUE;
        int smax = Integer.MIN_VALUE;
        
        // Calculate max
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max)
                max = arr[i];
        }

        // Calculate second max
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > smax && arr[i] != max)
                smax = arr[i];
        }
        System.out.println("Max Element : " + max);
        System.out.println("Sedond Max Element : " + smax);

    }
}
