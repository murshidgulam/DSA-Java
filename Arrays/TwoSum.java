package Arrays;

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
