/* Q: Print an arithmetic progression (AP) given the first term a,
   common difference d and number of terms n.
   Example: a = 2, d = 3, n = 5 -> Output: 2 5 8 11 14 */

package loops;

import java.util.Scanner;

public class ap {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first term :- ");
        int a = sc.nextInt(); // first term

        System.out.print("Enter the common difference :- ");
        int d = sc.nextInt(); // common difference

        System.out.print("Enter the total number of terms :- ");
        int n = sc.nextInt(); // no. of terms

        // for (int i = 1; i <= n; i++) {
        //     System.out.print(a + " ");
        //     a += d; // next term = current term(a) + common difference(d)
        // }

        for(int i = a; i <= (a + (n-1)*d); i += d){ // nth term = a + (n-1)*d //next term = current term(a) + common difference(d)
            System.out.print(i + " ");
        }
    }

}
