/*Q: Given an array of size n-1 containing distinct numbers from 1 to n
 with one number missing, find and return the missing number.
Example: arr = [1, 2, 3, 5] -> Output: 4 */

package Arrays.Basics;

import java.util.Scanner;

public class MissingElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter No. of Element of Array :- ");
        int num = sc.nextInt();
        int[] arr = new int[num];

        System.out.print("Enter the elements of array :- ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        int n= arr.length + 1;
        long sum = (n*(n+1))/2;
        long arrSum = 0;
        for(int i=0; i<arr.length; i++){
            arrSum += arr[i];
        }

        System.out.print("Missing Element : " + (sum-arrSum));
    }
}
