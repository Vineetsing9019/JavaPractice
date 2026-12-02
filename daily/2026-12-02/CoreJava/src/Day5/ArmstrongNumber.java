// Learning core java (day 5) - practice file from CoreJava, pushed 2026-12-02
package Day5;

public class ArmstrongNumber {

    public static void main(String[] args) {

        int num = 153;
        int original = num;   
        int sum = 0;          

        while (num != 0) {
            int digit = num % 10;                 
            sum = sum + (digit * digit * digit);   
            num = num / 10;                       
        }

        if (original == sum) {
            System.out.println(original + " is an Armstrong number");
        } else {
            System.out.println(original + " is NOT an Armstrong number");
        }
    }
}
