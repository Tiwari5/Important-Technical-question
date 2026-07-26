import java.util.Scanner;
//10. Find sum of digits of a number

public class SumOfDigits {
   public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
       int num = sc.nextInt();
       int sum = 0;
       while(num!=0){
           sum += num % 10;
           num = num/10;
       }
       System.out.println("The sum of digits will be : " + sum);
   }
}
