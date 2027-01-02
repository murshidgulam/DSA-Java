/* Q: Given an array and a target value, check using linear search
   whether the target is present in the array.
   Example: arr = [4, 2, 7, 1], target = 7 -> Output: Target Found */

package Arrays.Basics;

import java.util.Scanner;

public class LinearSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.print("Enter the elements of array : ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter the target elements of array : ");
        int target = sc.nextInt();
        boolean found = false; // False means element is missing

        for(int i =0; i<arr.length; i++){
            if(arr[i] == target){
                found = true;
                break;
            }
        }
        if(found) System.out.println("Target Found");
        else System.out.println("Target Missing");
    }
}
