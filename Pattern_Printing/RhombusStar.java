/* Q: Print the following pattern for n = 5: */

/*
        * * * * * 
      * * * * * 
    * * * * * 
  * * * * * 
* * * * * 
*/

package Pattern_Printing;

import java.util.Scanner;

public class RhombusStar {
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Eter a number: ");
        int num = sc.nextInt();

        for(int i=1; i<=num; i++){
            for(int j=1; j<=num-i; j++){
                System.out.print("  ");
            }
            for(int k=1; k<=num;k++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
