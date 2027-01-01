// Learning core java (day 9) - practice file from CoreJava, pushed 2027-01-01
package Day9;

public class ReverseString2 {

	public static void main(String[] args) {
		
		
		String s = "Vineetsing";
		String rev = "";
		
		
		for (int i = s.length() - 1; i >= 0; i--) {
			rev = rev + s.charAt(i);
		}
		
		System.out.println(rev);
	}
}

