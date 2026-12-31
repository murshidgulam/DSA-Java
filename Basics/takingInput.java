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
