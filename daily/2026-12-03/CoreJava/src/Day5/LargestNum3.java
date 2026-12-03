// Learning core java (day 5) - practice file from CoreJava, pushed 2026-12-03
package Day5;

public class LargestNum3 {
	public static void main(String[] args) {
		
		int num = 764768;
		int largest = 0;
		
		while(num != 0) {
			int digit = num  % 10;
			if(digit > largest) {
				largest = digit;
			}
			num = num / 10;
		}
		System.out.println(" largest number is " +  largest);
	}

}

