// Learning core java (day 8) - practice file from CoreJava, pushed 2026-12-15
package Day8;


import java.util.Scanner;
public class ReverseString {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
	     System.out.println("Enter a word ");
	     String s = sc.nextLine();
	     
	     String rev = "";
	     
	     for (int i = s.length()- 1; i >= 0 ; i--) {
	    	 rev   = rev + s.charAt(i);
	     }
	     System.out.println("REVERSED = " + rev);
	}
}
