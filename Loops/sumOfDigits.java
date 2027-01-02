/* Q: Take a number as input and find the sum of its digits.
   Example: num = 1234 -> Output: Sum of the digits = 10 */

package Loops;
import java.util.Scanner;
public class sumOfDigits {
public static void main(String[] args){

    Scanner sc = new Scanner(System.in);
    System.out.print("Enter a number :- ");
    int num = sc.nextInt();
    int sum = 0;
    while(num!=0){
        sum += num % 10;
        num/=10;
    }
    System.out.print("Sum of the digits = " + ((sum<0) ? -sum:sum));
}
}
