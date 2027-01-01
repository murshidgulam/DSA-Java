/* Q: Print the following pattern for n = 5: */

/*
1 
A B 
1 2 3 
A B C D 
1 2 3 4 5 
 */
package Pattern_Printing;

import java.util.Scanner;

public class AphaNumericLowerTriangle {
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number :- ");
        int num = sc.nextInt();
        
        for (int i = 1; i <= num; i++) { // No. of Lines
            
            for (int j = 1; j <= i; j++) { // No. of *
                
                if(i%2!=0){
                    System.out.print(j + " ");
                }
                
                else
                {
                    System.out.print((char)(j+64) + " "); 
                }
            }
            System.out.println();
        }
    }
}
