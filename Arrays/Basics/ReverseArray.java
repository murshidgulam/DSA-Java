/* Q: Given an array, reverse it in place using two pointers and print it.
   Example: arr = [1, 2, 3, 4, 5] -> Output: 5 4 3 2 1 */

package Arrays.Basics;

import java.util.Scanner;

public class ReverseArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int i=0;
        int j = arr.length-1;
        while(i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j]=temp;

            i++;
            j--;
        }
        
        for(int ele : arr){
            System.out.print(ele+" ");
        }
    }
}
