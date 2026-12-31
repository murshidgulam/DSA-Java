package Basics;
import java.util.Scanner;

public class simpleInterest {
public static void main(String[] args){
    Scanner s = new Scanner(System.in);

    double principal, rate, time, simpleInterest, maturityAmount;

    System.out.print("Enter the principal amount: ");
    principal = s.nextDouble();

    System.out.print("Enter the rate of interest: ");
    rate = s.nextDouble();

    System.out.print("Enter the time : ");
    time = s.nextDouble();

    simpleInterest = (principal*rate*time)/100;
    System.out.println("Simple Interest: " + simpleInterest);

    maturityAmount = principal + simpleInterest;
    System.out.println("Maturity Amount: " + maturityAmount);

}
}
