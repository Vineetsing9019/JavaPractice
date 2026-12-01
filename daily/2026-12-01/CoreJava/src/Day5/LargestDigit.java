package Day5;

public class LargestDigit {

	public static void main(String[] args) {

		int num = 13957;
		int largest = 0;

		while (num != 0) {
			int digit = num % 10;
			if (digit > largest) {
				largest = digit;
			}
			num = num / 10;
		}

		System.out.println("largest digit is " + largest);
	}
}