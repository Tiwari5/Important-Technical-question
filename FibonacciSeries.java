import java.util.Scanner;
//6. Print Fibonacci series up to N

public class FibonacciSeries {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int a=0,b=1;
        int num = sc.nextInt();
        System.out.print(a+" "+b);
        for(int i=1; i<=num; i++){
          int  c=a+b;
            System.out.print(" "+c);
            a=b;
            b=c;
        }
    }
}
