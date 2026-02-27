package Date_24_02_2026;

public class Reversetring_number {

	public static void main(String[] args) {
		//using string concatenation operator
		String str = "level";
		String rev = "";
		int len = str.length(); // 4

		for (int i = len - 1; i >= 0; i--) {
			rev = rev + str.charAt(i); // DCBA
		}

		System.out.println("Reversed string is: " + rev);

		if (rev.equals(str)) {
			System.out.println("Palindrome string");
		} else {
			System.out.println("Not Palindrome string");
		}
	}
}
