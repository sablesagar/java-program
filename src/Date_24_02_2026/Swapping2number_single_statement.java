package Date_24_02_2026;

public class Swapping2number_single_statement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int a=10, b=20;
		System.out.println("Before swapping values are.."+a+"  "+b);
		
		//single statement 
		
		b=a+b-(a=b);
		
		
		System.out.println("After swapping values are.."+a+"  "+b);
	}
	}


