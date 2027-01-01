/* Q: Print the following pattern for n = 5: */

/*
        1 
      1 2 
    1 2 3 
  1 2 3 4 
1 2 3 4 5 
*/

package Pattern_Printing;

import java.util.Scanner;

public class NumericTriangleVerticallyFlipped {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Eter a number: ");
        int num = sc.nextInt();

        for(int i=1; i<=num; i++){
            for(int j=1; j<=num-i; j++){
                System.out.print("  ");
            }
            for(int k=1; k<=i;k++){
                System.out.print(k+" ");
            }
            System.out.println();
        }
    }
}
