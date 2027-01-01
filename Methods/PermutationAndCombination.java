/* Q: Take n and r as input and calculate nCr and nPr using a
   factorial method.
   Example: n = 5, r = 2 -> Output: nCr : 10, nPr : 20 */

/*
nCr= n!/(r!*(n-r)!) 
nPr = n!/(n-r)! */

package Methods;

import java.util.Scanner;

public class PermutationAndCombination {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the value of n: ");
        int n = sc.nextInt();
        System.out.println("Enter the value of r: ");
        int r = sc.nextInt();

        int nCr = factorial(n) / (factorial(r) * factorial(n - r)); // nCr= n!/(r!*(n-r)!)
        int nPr = factorial(n) / factorial(n - r); // n!/(n-r)!

        System.out.println("nCr : " + nCr);
        System.out.println("nPr : " + nPr);

    }

    public static int factorial(int num) {
        int fact = 1;
        for (int i = 1; i <= num; i++) {
            fact *= i;
        }
        return fact;
    }
}
