/* Q: Given a sorted array of distinct integers, rearrange it into
   a wave-like array in-place: arr[0] >= arr[1] <= arr[2] >= arr[3] ...
   Example: arr = [1, 2, 3, 4, 5] -> Output: 2 1 4 3 5 */

package Arrays.Basics;

import java.util.Scanner;

public class WaveArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter No. of Element of Array :- ");
        int num = sc.nextInt();
        int[] arr = new int[num];

        System.out.print("Enter the elements of array (Sorted Form) :- ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        // Segregating Using Two-Pointers (Swapping)

        int i = 0;

        while (i < arr.length - 1) {
            int temp = arr[i];
            arr[i] = arr[i + 1];
            arr[i + 1] = temp;

            i += 2;
        }

        // print the segregated array
        for (int ele : arr) {
            System.out.print(ele + " ");
        }
    }

}
