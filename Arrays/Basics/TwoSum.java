/* Q: Given an array and a target sum, check whether any two elements
   of the array add up to the target.
   Example: arr = [2, 7, 11, 15], target = 9 -> Output: Two Sum Found */

package Arrays.Basics;

import java.util.Scanner;

public class TwoSum {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.print("Enter the elements of array : ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter the Two Sum : ");
        int twoSum = sc.nextInt();
        boolean flag = false; // False means element is missing

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == twoSum) {
                    flag = true;
                    break;
                }
            }
        }
        if (flag)
            System.out.println("Two Sum Found");
        else
            System.out.println("Two Sum Missing");
    }
}
