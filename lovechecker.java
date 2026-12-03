import java.util.Scanner;
public class loverCheck{
    public static void main(String [] agrs){
    
      Scanner input = new Scanner(System.in);
      System.out.print("Enter number of petals");
      int num1 = input.nextInt();
      
      System.out.print("Enter number of petals");
      int num2 = input.nextInt();
      
      if ((num1 % 2 != 0 && num2 % 2 != 0) || (num1 % 2 == 0 && num2 % 2 == 0)){
        System.out.print("flase");
      } else {
        System.out.print("ture");
      }
      input.close();
    }
}


