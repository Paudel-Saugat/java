package dayTwo;
import java.util.Random;
import java.util.Scanner;

class RockPaperGame{
    public static void main(String[] args){
        String Comp = "";
        Random r = new Random();
        int num = r.nextInt(3)+1;
        if (num == 1){
            Comp = "Rock";
        }
        if(num ==2)
        {
          Comp = "Paper";
        }
        if (num == 3){
            Comp = "Scissor";
        }
        System.out.println("Enter Your choice: Rock, Paper, Scissor::");
        Scanner sc = new Scanner(System.in);
        String choice = sc.next();
        System.out.println("\nThe Choice of Computer is: "+Comp);
        if(Comp.equals("Scissor")  && choice.equals("Rock") ||Comp.equals("Paper") && choice.equals("Scissor") || Comp.equals("Rock") && choice.equals("Paper")){
            System.out.println("You won the game");
        }
        else if(Comp.equals("Scissor") && choice.equals("Paper") || Comp.equals("Paper") && choice.equals("Rock") || Comp.equals("Rock") && choice.equals("Scissor")){
            System.out.println("You lost the game");
        }
        else{
        System.out.println("The Game is Draw");
        }
    }
}