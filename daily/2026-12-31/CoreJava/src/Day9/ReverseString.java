// Learning core java (day 9) - practice file from CoreJava, pushed 2026-12-31
package Day9;

public class ReverseString {
	public static void main(String[] args) {

		String s = "java";
		String rev = "";

		for (int i = s.length() - 1; i >= 0; i--) {
			rev = rev + s.charAt(i);
		}

		System.out.println(rev);
	}
}
