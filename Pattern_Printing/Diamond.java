/* Q: Print the following pattern for n = 5: */

/*
        * 
      * * * 
    * * * * * 
  * * * * * * * 
* * * * * * * * * 
  * * * * * * * 
    * * * * * 
      * * * 
        * 
*/
package Pattern_Printing;

import java.util.Scanner;

public class Diamond {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();

        // Method 1
        System.out.println("\n Method 1");
        for (int i = 1; i <= num * 2 - 1; i++) { // lines
            if (i <= num) {
                for (int j = 1; j <= num - i; j++) { // spaces
                    System.out.print("  ");
                }
                for (int j = 1; j <= 2 * i - 1; j++) { // stars
                    System.out.print("* ");
                }
            }

            else {
                for (int j = 1; j <= i - num; j++) { // spaces
                    System.out.print("  ");
                }
                for (int j = 1; j <= 2 * (num * 2 - i) - 1; j++) { // stars
                    System.out.print("* ");
                }
            }
            System.out.println();
        }

        // Method 2
        System.out.println("\n Method 2");
        for (int i = 1; i <= 2 * num - 1; i++) { // lines
            int a = i;
            if (i > num)
                a = 2 * num - i; // mirror: upar badhta, neeche ghatta

            for (int j = 1; j <= num - a; j++) { // spaces
                System.out.print("  ");
            }
            for (int j = 1; j <= 2 * a - 1; j++) { // stars
                System.out.print("* ");
            }
            System.out.println();
        }

        // Method 2
        System.out.println("\n Method 2");
        int nsp = num - 1;
        int nst = 1;
        for (int i = 1; i <= num; i++) { // lines
            for (int j = 1; j <= nsp; j++) { // spaces
                System.out.print("  ");
            }
            for (int j = 1; j <= nst; j++) { // stars
                System.out.print("*" + " ");
            }
            System.out.println();
            nsp -= 1;
            nst += 2;
        }

        nsp = 1;
        nst = 2 * num - 3;
        for (int i = 1; i <= num - 1; i++) { // lines
            for (int j = 1; j <= nsp; j++) { // spaces
                System.out.print("  ");
            }
            for (int j = 1; j <= nst; j++) { // stars
                System.out.print("*" + " ");
            }
            System.out.println();
            nsp += 1;
            nst -= 2;
        }
    }
}
