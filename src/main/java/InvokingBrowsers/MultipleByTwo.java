package InvokingBrowsers;

public class MultipleByTwo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr= {1,2,3,4,5,6,7,8,9,10};
		
		// find only multiple by 2 values from given array
		
		for (int i=0; i<arr.length; i++ )
		{
			
			if(arr[i] % 2==0)
				
			{
				System.out.println(arr[i]);
				
			}
			
			else
			
			{
				
				System.out.println(arr[i] +" Not divide by two");
			}
		}

	}

}
