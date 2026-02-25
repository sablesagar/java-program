package Date_24_02_2026;

public class MinMAxINArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = { 10, 300, 20, 5, 40, 90, 22 };
		int min = arr[0];
		int max = arr[0];

		int maxPosition = 0;
		int minPosition = 0;
		for (int i = 0; i < arr.length; i++) {

			if (min > arr[i]) // 20>2
			{
				min = arr[i];
				minPosition = i;

			}
		}
		System.out.println("minimum number from given array :" + min + " with " + minPosition + " position");

		for (int i = 0; i < arr.length; i++) {
			if (max < arr[i]) // 90<2
			{
				max = arr[i];// 90
				maxPosition = i;

			}
		}
		System.out.println("max number of given array : " + max + " with " + maxPosition + " position");

	}

}
