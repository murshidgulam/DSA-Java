/* Q: Take two numbers as input and print their sum, difference,
   product, quotient and remainder.
   Example: num1 = 10, num2 = 4 -> Output: 14.0, 6.0, 40.0, 2.5, 2.0 */

package Basics;

import java.util.Scanner;

public class amOperatioByTakingInput {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        System.out.print("Enter 1st number:- ");
        double num1 = s.nextDouble();
        System.out.print("Enter 2nd number:- ");
        double num2 = s.nextDouble();
        
        double sum =num1 + num2;
        double difference = num1 - num2;
        double product = num1 * num2;
        double quotient = num1 / num2;
        double remainder = num1 % num2;
      
               
        System.out.println("Sum : " + sum);  
        System.out.println("Difference : " + difference);
        System.out.println("Product : " + product);
        System.out.println("Quotient : " + quotient);
        System.out.println("Remainder : " + remainder);

    }
}
