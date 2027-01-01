/* Q: Print the following pattern for n = 10: */

/*
* * * * * * * * * * * * * * * * * * * 
* * * * * * * * *   * * * * * * * * * 
* * * * * * * *       * * * * * * * * 
* * * * * * *           * * * * * * * 
* * * * * *               * * * * * * 
* * * * *                   * * * * * 
* * * *                       * * * * 
* * *                           * * * 
* *                               * * 
*                                   * 
*/
package Pattern_Printing;

import java.util.Scanner;

public class Bridge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number :- ");
        int num = sc.nextInt();

        System.out.println(" \n Method 1");
        for(int i=1;i<num*2;i++)System.out.print("* ");

        for (int i = 1; i <= num-1; i++) {
            System.out.println();
            for (int j = 1; j<=num-i; j++) {
                System.out.print("* ");
            }
            for(int k=1;k<=2*i-1;k++){
                System.out.print("  ");
            }
            for (int j = 1; j<=num-i; j++) {
                System.out.print("* ");
            }  
        }
    }
}
