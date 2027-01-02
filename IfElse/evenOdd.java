/* Q: Take a number as input and check whether it is even or odd.
   Example: num = 4 -> Output: Even; num = 5 -> Output: Odd */

package IfElse;
import java.util.Scanner;
public class evenOdd {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
      System.out.print("Enter a number :- ");
    int num = sc.nextInt();
    if(num%2==0)
        System.out.println("Even");
    else
        System.out.println("Odd");
}
}
