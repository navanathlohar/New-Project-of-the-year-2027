
public class LargestNumberArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int[] arr= {20,33,55,10,5,100,105,24};
		int max=arr[0];
		
		for(int num:arr)
		{
			if(num>max)
			{
				max=num;
			}
		}
		System.out.println("Largest number is  "+max);
	}

}
