/* Q: Take a number n as input and print all even numbers from 0 to n.
   Example: n = 10 -> Output: 0 2 4 6 8 10 */

package loops;

import java.util.Scanner;

public class PrintEvenInteger {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number you till which you want the even numbers to be printed :- ");
        int num = sc.nextInt();

        for (int i = 0; i <= num; i++) {
            if (i % 2 == 0)
                System.out.print(i + " ");

        }
    }
}
