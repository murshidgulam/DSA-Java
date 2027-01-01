/* Q: Take the radius of a circle as input and print its circumference
   using circumference = 2 * 3.14 * radius.
   Example: radius = 5 -> Output: Circumference = 31.4 */

package Basics;

import java.util.Scanner;
public class takingInput {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        
        System.out.print("Enter the Radius of the circle:- ");
        double radius = s.nextDouble();
        double circumference = 2 * 3.14 * radius;
        System.out.println("Cicumference of the circle is " + circumference);
        }
}
