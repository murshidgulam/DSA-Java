/* Q: Print the following pattern for n = 5: */

/*
a b c d e 
A B C D E 
a b c d e 
A B C D E 
a b c d e 
*/
package Pattern_Printing;

import java.util.Scanner;

public class AlphabetSquare2 {
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number :- ");
        int num = sc.nextInt();
        
        for (int i = 1; i <= num; i++) { // No. of Lines
            
            for (int j = 1; j <= num; j++) { // No. of *
                
                if(i%2!=0){
                    System.out.print((char)(j+96) + " ");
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
