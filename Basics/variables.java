/* Q: Declare and initialize variables, update their values, and perform
   arithmetic operations with one variable and with two variables. */

package Basics;

public class variables {
    public static void main(String[] args) {


        int x; // declaration
        x = 5; // initialization
        System.out.println("x = " + x); // Print the value of x

        int y = 15; // declaration and initialization
        System.out.println("y = " + y); // Print the value of y

        x = 10; // Update the value of x
        System.out.println("x = " + x); // Print the updated value of x

        
        //Mathematical operations with variable
        x = x + 5; // Add 5 to x
        System.out.println("x = " + x); // Print the new value of x  

        x = x - 3; // Subtract 3 from x 
        System.out.println("x = " + x); // Print the updated value of x

        x = x * 2; // Multiply x by 2
        System.out.println("x = " + x); // Print the updated value of x  

        x = x / 2; // Divide x by 2
        System.out.println("x = " + x); // Print the updated value of x

        
        // Mathematical operations with two variables
        int sum = x + y; // Add x and y 
        System.out.println("sum = " + sum); // Print the sum of x and y

        int difference = y - x; // Subtract x from y
        System.out.println("difference = " + difference); // Print the difference of y and x  

        int product = x * y; // Multiply x and y
        System.out.println("product = " + product); // Print the product of x and y

        int quotient = y / x; // Divide y by x
        System.out.println("quotient = " + quotient); // Print the quotient of y and x

        int remainder = y % x; // Get the remainder of y divided by x
        System.out.println("remainder = " + remainder); // Print the remainder of y and x

    }
}
