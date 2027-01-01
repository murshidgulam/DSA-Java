/* Q: Print the following star rectangle pattern for rows = 5 and columns = 10: */

/*
* * * * * * * * * * 
* * * * * * * * * * 
* * * * * * * * * * 
* * * * * * * * * * 
* * * * * * * * * * 
*/
package Pattern_Printing;

import java.util.Scanner;

public class StarRectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter No. of rows :- ");
        int row = sc.nextInt();

        System.out.print("Enter No. of columns :- ");
        int col = sc.nextInt();

        for (int i = 1; i <= row; i++) { // No. of Lines
            for (int j = 1; j <= col; j++) { // No. of *
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
