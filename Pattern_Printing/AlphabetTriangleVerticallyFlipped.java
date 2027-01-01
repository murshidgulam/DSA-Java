/* Q: Print the following pattern for n = 5: */

/*
        A 
      B B 
    C C C 
  D D D D 
E E E E E
*/

package Pattern_Printing;

import java.util.Scanner;

public class AlphabetTriangleVerticallyFlipped {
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
                System.out.print((char)(i + 64) + " ");
            }

            System.out.println();
        }
    }
}
