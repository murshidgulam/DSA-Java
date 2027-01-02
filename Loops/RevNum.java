/* Q: Take a number as input and print its reverse.
   Example: num = 1234 -> Output: Reverse of the number = 4321 */

package Loops;

import java.util.Scanner;

public class RevNum {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number :- ");
        int num = sc.nextInt();
        int rev = 0;
        while (num != 0) {
            rev = (rev * 10) + (num % 10);
            num /= 10;
        }
        System.out.print("Reverse of the number = " + rev);
    }

}
