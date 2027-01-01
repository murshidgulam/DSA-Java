/* Q: Print the following pattern for n = 5: */

/*
A 
A B
A B C
A B C D
A B C D E
*/
package Pattern_Printing;

import java.util.Scanner;

public class AlphabetLowerTriangle {
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number :- ");
        int num = sc.nextInt();
        for (int i = 1; i <= num; i++) { // No. of Lines
            for (int j = 1; j <= i; j++) { // No. of *
                System.out.print((char)(j + 64) + " ");
            }
            System.out.println();
        }
    }
}
