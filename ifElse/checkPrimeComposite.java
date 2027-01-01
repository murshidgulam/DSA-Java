/* Q: Take a number as input and check whether it is prime, composite,
   or neither prime nor composite.
   Example: num = 7 -> prime; num = 8 -> composite; num = 1 -> neither */

package ifElse;
import java.util.Scanner;
public class checkPrimeComposite {  
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        boolean isPrime = true;

       //for(int i = 2; i <= num / 2; i++) {
       for(int i = 2; i <= Math.sqrt(num); i++) { // this increases efficiency and decreases time complexity by reducing the number of iterations needed to check for primality and 
            if (num % i == 0) {
                isPrime = false;
                break;
            }
        }

        if (num <= 1) {
            System.out.println(num + " is neither prime nor composite.");
        } else if (isPrime) {
            System.out.println(num + " is a prime number.");
        } else {
            System.out.println(num + " is a composite number.");
        }
    }
}