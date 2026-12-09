// Learning core java (day 6) - practice file from CoreJava, pushed 2026-12-09
package Day6;

public class ArraySumJava {
public static void main(String[] args) {
	
	int s[] = {10, 20 , 30 , 40 , 50 };
	
	
	int sum = 0;
	
	for (int i = 0; i < s.length ; i++) {
		 sum = sum + ( s[i]);
		 
	}
		System.out.println("sum = " + sum);
		
		System.out.println("average =" + sum/ s.length);
	}
}


