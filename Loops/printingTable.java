/* Q: Take a number as input and print its multiplication table up to 10.
   Example: num = 5 -> Output: 5 * 1 = 5, 5 * 2 = 10, ... 5 * 10 = 50 */

package Loops;

import java.util.Scanner;

public class printingTable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number you want the table to be printed :- ");
        int num = sc.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " * " + i + " = " + (num * i));
        }
    }
}
