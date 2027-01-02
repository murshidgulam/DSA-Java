/* Q: Given an array, rotate it to the left by d steps.
   Example: arr = [1, 2, 3, 4, 5], d = 2 -> Output: 3 4 5 1 2 */
   
package Arrays.Basics;

import java.util.Scanner;
public class RotateArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter No. of Element of Array :- ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.print("Enter the elemnts of array :- ");
        for(int i = 0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }
        System.out.print("Enter the rotation steps :- ");
        int d = sc.nextInt();
        d = d%n;
        reverse(arr, 0,d-1);
        reverse(arr, d, n-1);
        reverse(arr, 0,n-1);
        System.out.print("Roatated array :- ");
        for(int ele : arr){
            System.out.print(ele + " ");
        }
                
    }

    public static void reverse(int[] arr, int i, int j){
        while(i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }
}
