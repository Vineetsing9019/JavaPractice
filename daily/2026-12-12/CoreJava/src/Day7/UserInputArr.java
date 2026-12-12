// Learning core java (day 7) - practice file from CoreJava, pushed 2026-12-12
package Day7;

import java.util.Iterator;
import java.util.Scanner;

public class UserInputArr {
	
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter Size");
		
		int n = scanner.nextInt();
		
		
		int[] a =  new int[n];
		System.out.println("ENTER " + n + " Numbers");
		
		for (int i = 0; i < n; i++) {
			a[i] = scanner.nextInt();
		}
		
		System.out.println("You Entered :");
	
		for (int i = 0 ; i < n; i++) {
			System.out.println(a[i] + " ");
			
			
		}
		
		
	}

}

