package Date_24_02_2026;

import java.util.Scanner;

public class ReveseNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Please Enter Number Sagar sir:");
		int num=sc.nextInt();
		
		//usining stringbuffer class
		
		StringBuffer sb=new StringBuffer(String.valueOf(num));
		StringBuffer rev=sb.reverse();
		
		System.out.println("Reverse number is:" + rev);		
	}

}


