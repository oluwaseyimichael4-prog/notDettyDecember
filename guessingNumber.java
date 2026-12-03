import java.util.Scanner;
public class guessingNumber {
    public static void main(String[] args) {
    
    Scanner input = new Scanner(System.in);
    
    System.out.print("enter a guess number: ");
    int number = input.nextInt();
    
    int secretNum = 14;
    while (secretNum != number){
      System.out.print("guess again: ");
      number = input.nextInt();
         
    }
    System.out.println("Congratulation");
    
    input.close();
    }
}
