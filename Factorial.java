import java.util.Scanner;
//5. Find factorial of a number
public class Factorial {
    public  int main() {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int sum = 1;
        for (int a = 1; a <= num; a++) {
            sum *= a;
        }
        return sum;
    }
    public static void main(String [] args){
        Factorial obj = new Factorial();
        System.out.println(obj.main());
    }
}
