/* Q: Given an array of only 0s and 1s in random order, segregate
   0s to the left side and 1s to the right side, in-place.
   Example: arr = [0, 0, 1, 1, 0] -> Output: 0 0 0 1 1 */

package Arrays;

import java.util.Scanner;;

public class Segregate0and1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter No. of Element of Array :- ");
        int num = sc.nextInt();
        int[] arr = new int[num];

        System.out.print("Enter the elements of array(0 and 1 only) :- ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        int countZeroes = 0;
        int countOnes = 0;

        // Counting no. of 0 and 1
        for (int ele : arr) {
            if (ele == 0)
                countZeroes++;
            else
                countOnes++;
        }

        // Segrating 0 and 1
        for (int i = 0; i < arr.length; i++) {
            if (i < countZeroes)
                arr[i] = 0;
            else
                arr[i] = 1;
        }
        
        // print the segregated array
        for(int ele : arr){
            System.out.print(ele + " " );
        }

    }

}
