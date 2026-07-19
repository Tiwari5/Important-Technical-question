import java.sql.SQLOutput;
import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int res = num;
        int sum = 0;
        while(num != 0){
            int digit = num % 10;
            sum += digit * digit * digit;
             num = num/10;
        }
        System.out.println(res == sum ? "Armstrong Number":"Not a Armstrong Number");
        }
    }

