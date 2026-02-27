package Date_24_02_2026;

public class Reverse_number_stringbuffer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str = "level";

		String rev = new StringBuffer(str).reverse().toString();
		System.out.println("Reversed string is: " + rev);

		if (str.equals(rev)) {
		    System.out.println("Palindrome string");
		} else {
		    System.out.println("Not Palindrome string");
		}
	}
}
