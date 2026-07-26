import java.util.Scanner;
//4. Check if number is Palindrome (121 → yes)
public class Palindrome {
    public static void main (String [] args){
        Scanner sc= new Scanner(System.in);
        int num = sc.nextInt();
        int temp = num;
        int res = 0;
        while(num != 0){
            res = res * 10 + num % 10;
            num= num/10;
        }
        System.out.println(temp == res? "Palindrome number":"No Palindrome Number");
    }
}
