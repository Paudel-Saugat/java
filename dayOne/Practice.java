package dayOne;
import java.util.Scanner;

public class Practice {
    public static void main(String[] args){
        System.out.println("Practice");
        Scanner sc = new Scanner(System.in);
        System.out.println("Input length of the box:");
        int length = sc.nextInt();
        System.out.println("Input Breadth of the box: ");
        int breadth = sc.nextInt();
        int area = length*breadth;
        System.out.println("The area is: "+area);        
    }
    
}
