/* Q: Take cost price and selling price as input and calculate the
   profit or loss along with its percentage.
   Example: cp = 100, sp = 120 -> Output: profit of 20.0, Profit % = 20.0% */

package IfElse;

import java.util.Scanner;

public class profitLoss {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Your cost price :- ");
        double cp = sc.nextDouble();

        System.out.print("Enter Your selling price :- ");
        double sp = sc.nextDouble();

        if (cp > sp) {
            double loss = cp - sp;
            System.out.println("You had a loss of " + loss);
            System.out.println("Loss % = " + (loss/cp*100) + "%");

        }

        else if (cp < sp) {
            double profit = sp - cp;
            System.out.println("You had a profit of " + profit);
            System.out.println("Profit % = " + (profit/cp*100) + "%");
        }

        else
            System.out.println("You neither had profit nor loss " );
    }
}
