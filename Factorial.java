import java.util.Scanner;

public class Factorial {
    public static void main(String[] args){
      Scanner sc= new Scanner(System.in);
        System.out.print("Enter the Number : ");
      int num = sc.nextInt();
      long totalFactorial = 1;

      if(num <= 0){
          System.out.println("Enter valid Factorial Number");
      }else{
          for(int i=1; i<=num; i++){
              totalFactorial *= i;
          }
          System.out.println("The Factorial of " + num+ " is : " +totalFactorial );
      }
    }
}
