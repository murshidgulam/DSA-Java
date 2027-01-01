/* Q: Print the following pattern for n = 5: */

/*
        * 
      * * 
    * * * 
  * * * * 
* * * * * 
*/

package Pattern_Printing;

import java.util.Scanner;

public class StarTriangleVerticallyFlipped {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number :- ");
        int num = sc.nextInt();

        // METHOD 1
        System.out.println(" \n Method 1");
        for (int i = 1; i <= num; i++) {
            
            for (int j = 1; j <= (num - i); j++) { // Printing spaces
                System.out.print("  ");
            }

            for (int k = 1; k <= i; k++) { // Printing *
                System.out.print("* ");
            }

            System.out.println();
        }

        // METHOD 2
        System.out.println("\n Method 2");
        for (int i = 1; i <= num; i++) {
            for (int j = 1; j <= num; j++) {
                if (j + i <= num) {
                    System.out.print("  ");
                } else {
                    System.out.print("* ");
                }
            }
             System.out.println();
        }


        // METHOD 3
        System.out.println("\n Method 3");
        for (int i = 1; i <= num; i++) {
            for (int j = 1; j <= num; j++) {
                if (j + i > num) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
             System.out.println();
        }
    
    }
}
