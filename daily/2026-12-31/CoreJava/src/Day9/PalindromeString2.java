// Learning core java (day 9) - practice file from CoreJava, pushed 2026-12-31
package Day9;

public class PalindromeString2 {

	public static void main(String[] args) {
		
		String s = "noon";
		String rev = "";
		
		for(int i = s.length()-1 ; i >= 0; i--) {
			rev = rev + s.charAt(i);
		}
		
		
		if (s.equals(rev)) {
			System.out.println("Its a palindrome");
			
		}
		
		else {
			System.out.println("Its not a palindrome");
		}
		
	}
}

