/* Q: Print the following pattern for n = 10: */

/*
1 
2 3 
4 5 6 
7 8 9 10 
11 12 13 14 15 
16 17 18 19 20 21 
22 23 24 25 26 27 28 
29 30 31 32 33 34 35 36 
37 38 39 40 41 42 43 44 45 
46 47 48 49 50 51 52 53 54 55 
 */
package Pattern_Printing;

import java.util.Scanner;

public class FloydsTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a Number :- ");
        int num = sc.nextInt();
        int count = 0;
        for (int i = 1; i <= num; i++) { // No. of Lines
            for (int j = 1; j <= i; j++) { // No. of *
                System.out.print((++count) + " ");
            
            }
            System.out.println();
        }
    }
}
