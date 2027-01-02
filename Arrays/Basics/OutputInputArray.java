/* Q: Take array elements as input, print them, and also print
   double of every element.
   Example: arr = [1, 2, 3] -> Output: 1 2 3 and 2 4 6 */

package Arrays.Basics;
import java.util.Scanner;
public class OutputInputArray {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();
        
        int[] arr = new int[n];

        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("The elements of the array are: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println("\nThe double of elements of the array are: ");
        for (int i = 0; i < n; i++) {
            System.out.print(2 * arr[i] + " ");
        }
    }

}
