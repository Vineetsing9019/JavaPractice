package Day5;

public class ArmstrongNumber3 {
	public static void main(String[] args) {
		
		int num = 16234;
		int orignal   = num;
		int sum = 0;
		
		while(num  != 0) {
			int digit = num % 10;
			sum = sum + ( digit * digit * digit);
			num = num / 10;
		}
		if( orignal == sum) {
			System.out.println(orignal + " is a armstrong");
		}
		else {
			System.out.println(orignal + " is not a armstrong");
		}
	}

}
