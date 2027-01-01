/* Q: Write a method sum(a, b) with parameters and call it with
   arguments to print the sum of two numbers.
   Example: sum(12, 15) -> Output: Sum : 27 */

package Methods;

public class Arguements {
    public static void sum(int a, int b) /*Parameters*/ { 
        System.out.println("Sum : " + (a + b));
    }

    public static void main(String[] args) {
        sum(12, 15); // Arguments
    }
}
