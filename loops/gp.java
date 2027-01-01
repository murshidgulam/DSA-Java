/* Q: Take the first term, common ratio and number of terms as input
   and print the geometric progression (GP).
   Example: a = 2, r = 3, n = 4 -> Output: 2 6 18 54 */

package loops;

import java.util.Scanner;

public class gp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first term :- ");
        int a = sc.nextInt(); // first term

        System.out.print("Enter the common ratio :- ");
        int r = sc.nextInt(); // common ratio

        System.out.print("Enter the total number of terms :- ");
        int n = sc.nextInt(); // no. of terms


        for (int i = a; i <= (a *Math.pow(r, n - 1)); i *= r) { // nth term = a * r^(n-1)
            System.out.print(i + " ");
        }
    }

}
