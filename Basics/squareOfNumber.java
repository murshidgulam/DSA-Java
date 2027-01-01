/* Q: Take a number as input and print its square.
   Example: num = 5 -> Output: Square of 5.0 is 25.0 */

package Basics;
import java.util.Scanner;

public class squareOfNumber {
 public static void main(String[] args){
    Scanner s = new Scanner(System.in);
    
    System.out.print("Enter a number:- ");
    double num = s.nextDouble();
    double square = num * num;
    System.out.println("Square of " + num + " is " + square); 
}
}
