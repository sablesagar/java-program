package Date_24_02_2026;

public class Swapping2Number_logic3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=10, b=20;
		System.out.println("Before swapping values are.."+a+"  "+b);
		
		a=a*b;  //10*20=200
		b=a/b;   //200-20=10
		a=a/b;  ///200/10=20;
		
		System.out.println("After swapping values are.."+a+"  "+b);
	}

}
