package ifElse;

import java.util.Scanner;

public class checkForInteger {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number :- ");
        double num = sc.nextDouble();

        if (num % 1 == 0)
            System.out.println(num + " is Integer");
        else
            System.out.println(num + " is not an Integer");
    }
}
