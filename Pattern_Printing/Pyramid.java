/* Q: Print the following pattern for n = 5: */

/* 
        * 
      * * * 
    * * * * * 
  * * * * * * * 
* * * * * * * * * 
*/
package Pattern_Printing;


import java.util.Scanner;

public class Pyramid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         System.out.print("Enter a number : ");
        int num = sc.nextInt();
        // Method 1
        System.out.println("\n Method 1");
        for (int i = 1; i <= num; i++) { // lines
            for (int j = 1; j <= num - i; j++) { // spaces
                System.out.print("  ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) { // stars
                System.out.print("*" + " ");
            }
            System.out.println();
        }

        // Method 2
        System.out.println("\n Method 2");
        int nsp = num-1;
        int nst =1 ;
        for (int i = 1; i <= num; i++) { // lines
            for (int j = 1; j <= nsp; j++) { // spaces
                System.out.print("  ");
            }
            for (int j = 1; j <= nst; j++) { // stars
                System.out.print("* ");
            }
            System.out.println();
            nsp-=1;
            nst+=2;
        }
    }
}

