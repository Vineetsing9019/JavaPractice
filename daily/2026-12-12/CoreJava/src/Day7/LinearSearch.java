package Day7;

public class LinearSearch {
	public static void main(String[] args) {

		int[] a = {45, 12, 78, 3, 56};
		int key = 78;

		int pos = -1;                      // -1 = not found yet

		for (int i = 0; i < a.length; i++) {
			if (a[i] == key) {             // match?
				pos = i;                   // save the index
				break;                     // stop searching
			}
		}

		if (pos == -1) {
			System.out.println(key + " not found");
		} else {
			System.out.println(key + " found at index " + pos);
		}
	}
}