/* Q: Merge two sorted arrays into a single sorted array.
   Example: arr1 = [1, 3, 5], arr2 = [2, 4, 6]
   -> Output: 1 2 3 4 5 6 */

package Arrays.Basics;

import java.util.Scanner;

public class MergeTwoSortedArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input of both sorted arrays
        int[] arr1 = takeInput(sc, "1st");
        int[] arr2 = takeInput(sc, "2nd");

        // Answer array size = sum of both sizes
        int[] arrAns = new int[arr1.length + arr2.length];
        int i = 0; // pointer for arr1
        int j = 0; // pointer for arr2
        int k = 0; // pointer for arrAns

        // Compare both arrays and put the smaller element first
        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] < arr2[j]) {
                arrAns[k] = arr1[i];
                i++;
            } else {
                arrAns[k] = arr2[j];
                j++;
            }
            k++;
        }

        // If elements are left in arr1, copy them all
        while (i < arr1.length) {
            arrAns[k] = arr1[i];
            i++;
            k++;
        }

        // If elements are left in arr2, copy them all
        while (j < arr2.length) {
            arrAns[k] = arr2[j];
            j++;
            k++;
        }

        // Print the merged array
        for (int ele : arrAns) {
            System.out.print(ele + " ");
        }
    }

    // Function to take input of an array
    static int[] takeInput(Scanner sc, String name) {
        System.out.print("Enter No. of Element of " + name + " Array :- ");
        int num = sc.nextInt();
        int[] arr = new int[num];

        System.out.print("Enter the elements of " + name + " array (Sorted) :- ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        return arr;
    }
}