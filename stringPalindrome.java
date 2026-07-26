import java.util.Scanner;
//9. Check if a string is Palindrome

public class stringPalindrome {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String original = str;
        String reverse = "";
        for(int i = str.length() - 1; i>=0; i--){
            reverse += str.charAt(i);
        }
        if(original.equals(reverse)){
            System.out.println("Palindrome String!! " );
        }else{
            System.out.println("Not a Palindrome String");
        }
    }
}
