package loops;

import java.util.Scanner;

public class PrintEvenInteger {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number you till which you want the even numbers to be printed :- ");
        int num = sc.nextInt();

        for (int i = 0; i <= num; i++) {
            if (i % 2 == 0)
                System.out.print(i + " ");

        }
    }
}
