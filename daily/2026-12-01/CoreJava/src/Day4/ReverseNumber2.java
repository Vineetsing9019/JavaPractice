// Learning core java (day 4) - practice file from CoreJava, pushed 2026-12-01
package Day4;

public class ReverseNumber2 {
	
	public static void main(String[] args) {
		
	
	
	int num = 4321;
	int rev = 0;
	
	while(num != 0) {
		int digit = num % 10;
		rev = rev * 10 + digit;
		num = num / 10;
		
	}
	System.out.println(" reverse number is: " + rev);
}
}
