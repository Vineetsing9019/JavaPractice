// Learning core java (day 9) - practice file from CoreJava, pushed 2026-12-31
package Day9;

public class PalindromeString {
	
	public static void main(String[] args) {
		
		String s = "madam";
		String rev = "";
		
		for (int i = s.length() -1 ; i >= 0 ; i--) {
			rev = rev + s.charAt(i);
		}
		
		if(s.equals( rev)) {
			System.out.println("Its a Palindome");
		} else {
			System.out.println("Its not a Palindome");
		}
		
		
	}

}

