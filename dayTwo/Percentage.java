package dayTwo;
import java.util.Scanner;

class Percentage{
    public static void main(String[] args){
    System.out.println("Enter marks of the five subjects:");
    System.out.println("Enter marks of Math subject:");
    Scanner sc = new Scanner(System.in);
    int m = sc.nextInt();
    System.out.println("Enter marks of Science subject:");
    int science = sc.nextInt();
    System.out.println("Enter marks of Nepali subject:");
    int nepali = sc.nextInt();
    System.out.println("Enter marks of English subject:");
    int english = sc.nextInt();
    System.out.println("Enter marks of Social subject:");
    int social = sc.nextInt();
    float percen = (m+science+nepali+english+social)/5;
    System.out.println("The average of 5 subjects are:"+percen);
    }
}


    

