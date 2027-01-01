/* Q: Print the following pattern for n = 5: */

/*
    *     
    *     
* * * * * 
    *     
    *     
*/
package Pattern_Printing;

import java.util.Scanner;

public class StarPlus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter No. a number :- ");
        int num = sc.nextInt();
        num = num % 2==0 ? num+=1 : num;

        for (int i = 1; i <= num; i++) { // No. of Lines
            for (int j = 1; j <= num; j++) { // No. of *

                if (j == num / 2 + 1 || i == num / 2 + 1) {
                    System.out.print("* ");
                    
                }

                else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
