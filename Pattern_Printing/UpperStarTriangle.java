/* Q: Print the following pattern for n = 5: */

/*
* * * * * 
  * * * * 
    * * * 
      * * 
        * 
*/

package Pattern_Printing;

import java.util.Scanner;

public class UpperStarTriangle {
 public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number :- ");
        int num = sc.nextInt();

        // METHOD 1
        System.out.println(" \n Method 1");
        for (int i = 1; i <= num; i++) {
            
             for (int j = 1; j <= i-1; j++) { // Printing *
                System.out.print("  ");
            }

            for (int k = 1; k <= (num - i+1); k++) { // Printing spaces
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
