/* Q: Write a simple void method and call it from the main method.
   Example: Output: Main, then My name is Murshid */

package Methods;

public class Syntax {
    public static void murshid() {
        System.out.println("My name is Murshid");
    }

    public static void main(String args[]) {
        System.out.println("Main");
        murshid();
    }
}
