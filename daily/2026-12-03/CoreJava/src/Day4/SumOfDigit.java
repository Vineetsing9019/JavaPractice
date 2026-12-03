// Learning core java (day 4) - practice file from CoreJava, pushed 2026-12-03
package Day4;

public class SumOfDigit {
	
	public static void main(String[] args) {
		
	
	
	int num = 12345;
	int sum = 0;
	
	while(num != 0) {
		int digit = num % 10;
		sum = sum + digit;
		num = num / 10;
		
	}
	
	System.out.println("Sum Of Digits Is:" + sum);

}
}
