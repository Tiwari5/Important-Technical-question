import java.util.Scanner;
//2. Find if a number is prime or not

public class PrimeNumber {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        Boolean prime = true;
        if(num <= 1){
            prime = false;
        }
        for(int i=2; i<= Math.sqrt(num); i++){
            if(num % i == 0){
                prime = false;
                break ;
            }
        }
        System.out.println(prime ? "Prime Number" : "Not Prime Number");
    }
}
