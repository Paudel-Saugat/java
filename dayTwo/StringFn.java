package dayTwo;
import java.util.Scanner;

class StringFn{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.println("The entered integer is: "+a);
        String name = "Saugat";
        int leng = name.length();
        System.out.println("The length is:"+leng);
        String ucase = name.toUpperCase();
        System.out.println("The string in uppercase is: "+ucase);
        String lcase = name.toLowerCase();
        System.out.println("The String in lowercase is: "+lcase);
    }
}
