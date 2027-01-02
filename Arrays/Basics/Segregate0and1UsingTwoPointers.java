/* Q: Given an array of only 0s and 1s in random order, segregate
0s to the left side and 1s to the right side, in-place.
Example: arr = [0, 0, 1, 1, 0] -> Output: 0 0 0 1 1 */

/* Using Two Pointers */

package Arrays.Basics;

import java.util.Scanner;;

public class Segregate0and1UsingTwoPointers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter No. of Element of Array :- ");
        int num = sc.nextInt();
        int[] arr = new int[num];

        System.out.print("Enter the elements of array(0 and 1 only) :- ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        // Segregating Using Two-Pointers (Swapping)

        int i = 0;
        int j = arr.length - 1;

        while (i < j) {
            if (arr[i] == 0)
                i++;
            else if (arr[j] == 1)
                j--;
            else if (arr[i] == 1 && arr[j] == 0) {
                arr[i] = 0;
                arr[j] = 1;
                i++;
                j--;
            }
        }
        // print the segregated array
        for (int ele : arr) {
            System.out.print(ele + " ");
        }
    }

}
