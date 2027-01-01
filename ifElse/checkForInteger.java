/* Q: Take a number as input and check whether it is an integer or not.
   Example: num = 5.0 -> Output: 5.0 is Integer; num = 5.5 -> not an Integer */

package ifElse;

import java.util.Scanner;

public class checkForInteger {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number :- ");
        double num = sc.nextDouble();

        if (num % 1 == 0)
            System.out.println(num + " is Integer");
        else
            System.out.println(num + " is not an Integer");
    }
}
