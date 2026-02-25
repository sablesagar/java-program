package Date_24_02_2026;

import java.util.Scanner;

public class ReverseNumber_StringBuilder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Please Enter Number Sagar sable sir:");
		int num=sc.nextInt();
		
		//StringBuilder class
		StringBuilder sbl=new StringBuilder();
		sbl.append(num);
		StringBuilder rev=sbl.reverse();
		
		System.out.println("Reverse number is:" + rev);	
		
		
		
		
	}

}
