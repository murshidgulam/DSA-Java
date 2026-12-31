package Arrays;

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
