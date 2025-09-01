import java.util.*;

public class StringMethod{
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter a string as an  input to check whether it is palindrome or not");
        String input = scanner.nextLine();
    }
}
public static boolean is palindrome(String str) {
    int left = 0, right=str.length()-1;
    while(left<right){
        if(str.charAt(left) !=str.chatAt(right)) {
            return false;
        }

        left++;
        right--;
    }
    return true;
}