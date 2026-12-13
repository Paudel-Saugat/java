package dayOne;

import java.util.Scanner;

public class TakingInput{
    public static void main(String[] args){
        System.out.println("Taking Inputs From the user");
        System.out.println("Input the first number:");
        Scanner sca = new Scanner(System.in);
        int a = sca.nextInt();
        System.out.println("Input the second number:");
        int x = sca.nextInt();
        int sum = a+x;
        System.out.println("The sum of the two numbers is: " + sum);
    }
}
