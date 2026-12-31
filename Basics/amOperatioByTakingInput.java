package Basics;

import java.util.Scanner;

public class amOperatioByTakingInput {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        System.out.print("Enter 1st number:- ");
        double num1 = s.nextDouble();
        System.out.print("Enter 2nd number:- ");
        double num2 = s.nextDouble();
        
        double sum =num1 + num2;
        double difference = num1 - num2;
        double product = num1 * num2;
        double quotient = num1 / num2;
        double remainder = num1 % num2;
      
               
        System.out.println("Sum : " + sum);  
        System.out.println("Difference : " + difference);
        System.out.println("Product : " + product);
        System.out.println("Quotient : " + quotient);
        System.out.println("Remainder : " + remainder);

    }
}
