package Date_24_02_2026;

public class Countnumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       int num=123456;
      int  count=0;
       while(num>0)
       {
    	   num=num/10;
    	   count++;
       }
       System.out.println("Count of digits:"+count);
	}

}
