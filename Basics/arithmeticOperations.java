/* Q: Perform arithmetic operations (+, -, *, /, %) on two numbers,
   first with int values and then with double values.
   Example: a = 10, b = 4 -> Sum: 14, Difference: 6, Product: 40, Quotient: 2, Remainder: 2 */

package Basics;

public class arithmeticOperations {
 public static void main(String[] args) {
       
        // Integer operations
        System.out.println("Arithmetic Operations");

        int a = 10;
        int b = 4;
        System.out.println("a = " + a);
        System.out.println("b = " + b); 


        // Addition
        int sum = a + b;
        System.out.println("Sum: " + sum);

        // Subtraction
        int difference = a - b;
        System.out.println("Difference: " + difference);

        // Multiplication
        int product = a * b;
        System.out.println("Product: " + product);

        // Division
        int quotient = a / b;
        System.out.println("Quotient: " + quotient);

        // Remainder (Modulus - "%")
        int remainder = a % b;
        System.out.println("Remainder: " + remainder);

        // Data type operations
        System.out.println("\nData Type Operations:");

        double x = 10, y = 4;  // Declaring and initializing two variables at a time.
        System.out.println("x = " + x); 
        System.out.println("y = " + y);
        
        // Addition 
         double sumDouble = x + y;
         System.out.println("Sum (double): " + sumDouble);  

         // Differerence
         double differenceDouble = x - y;
         System.out.println("Difference (double): " + differenceDouble);

         // Multiplication
         double productDouble = x * y;      
        System.out.println("Product (double): " + productDouble);

        // Division
        double quotientDouble = x / y;
        System.out.println("Quotient (double): " + quotientDouble);

        //Remainder
        double remainderDouble = x % y;
        System.out.println("Remainder (double): " + remainderDouble);

        
    }
}
