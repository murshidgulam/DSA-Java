/* Q: Print the following pattern for n = 7: */

/*
1 
0 1 
1 0 1 
0 1 0 1 
1 0 1 0 1 
0 1 0 1 0 1 
1 0 1 0 1 0 1 
*/

package Pattern_Printing;

import java.util.Scanner;

public class BinaryTriangle {
 public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a Number :- ");
        int num = sc.nextInt();
        for (int i = 1; i <= num; i++) { // No. of Lines
            for (int j = 1; j <= i; j++) { // No. of *
              
                if((i+j)%2==0){
                 System.out.print(1 + " ");
               }

               else{
                 System.out.print(0 + " ");
               }
            
            }
            System.out.println();
        }
    }
}
