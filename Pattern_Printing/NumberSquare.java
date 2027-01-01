/* Q: Print the following pattern for n = 5: */

/*
1 2 3 4 5 
1 2 3 4 5 
1 2 3 4 5 
1 2 3 4 5 
1 2 3 4 5 
 */
package Pattern_Printing;

import java.util.Scanner;

public class NumberSquare {
public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number :- ");
        int num = sc.nextInt();

        for (int i = 1; i <= num; i++) { // No. of Lines
            for (int j = 1; j <= num; j++) { // No. of *
                System.out.print(j+" ");
            }
            System.out.println();
        }
}
}
