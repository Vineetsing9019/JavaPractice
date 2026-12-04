// Learning core java (day 4) - practice file from CoreJava, pushed 2026-12-04
package Day4;

public class Palindrome {

    public static void main(String[] args) {

        int num = 1001;
        int original = num;   
        int rev = 0;

        while (num != 0) {
            int digit = num % 10;      
            rev = rev * 10 +  digit;
            num = num / 10;            
        }

        if (rev == original) {
            System.out.println(original + " Is a palindrome");
        } else {
            System.out.println(original + " Is NOT a palindrome");
        }
    }
}
