/* Q: Given an array, print all the negative elements.
   Example: arr = [3, -2, 5, -7, 1] -> Output: -2 -7 */

package Arrays.Basics;
import java.util.Scanner;
public class NegativeElemOfArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();
        
        int[] arr = new int[n];

        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("The negative elements of the array are: ");
        for (int i = 0; i < n; i++) {
            if(arr[i] < 0){
                System.out.print(arr[i] + " ");
            }
        }
    }
}
