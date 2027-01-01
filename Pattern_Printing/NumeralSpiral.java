/* Q: Print the following pattern for n = 5: */

/* 
1 1 1 1 1 1 1 1 1 
1 2 2 2 2 2 2 2 1 
1 2 3 3 3 3 3 2 1 
1 2 3 4 4 4 3 2 1 
1 2 3 4 5 4 3 2 1 
1 2 3 4 4 4 3 2 1 
1 2 3 3 3 3 3 2 1 
1 2 2 2 2 2 2 2 1 
1 1 1 1 1 1 1 1 1 
*/
package Pattern_Printing;

import java.util.Scanner;

public class NumeralSpiral {
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number :- ");
        int num = sc.nextInt();

        for (int i = 1; i <= 2*num-1; i++) { // No. of Lines
            for (int j = 1; j <= 2*num-1; j++) { // No. of *
                int a=i,b=j;
                if(i>num) a=2*num-i;
                if(j>num) b=2*num-j;

                System.out.print((a<b?a:b) + " ");
            }
            System.out.println();
        }
    }
}
