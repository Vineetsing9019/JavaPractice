// Learning core java (day 5) - practice file from CoreJava, pushed 2026-12-01
package Day5;

public class CountDigits {

	public static void main(String[] args) {
		int num = 12345;
		int count = 0;
		
		while(num != 0) {
			int digit = num % 10;
			 count = count + 1;
			 num = num/ 10;
			
		}
		System.out.println("Count of digits = " + count);
	}
}

