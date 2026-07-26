import java.util.Scanner;
//1. Print even and odd numbers from 1 to N

public class EvenOdd{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num = sc.nextInt();
       for(int i=0; i<=num; i++){
           if(i%2 == 0){
               System.out.println("Even Number : "+ i);
           }else{
               System.out.println("Odd Number : "+ i);
           }
       }
    }
}