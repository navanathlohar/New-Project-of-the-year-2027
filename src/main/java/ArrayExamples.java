
public class ArrayExamples {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int[] arr= {21,44,55,22,90,42,11,100};
		String[] arr2= {"A","B", "C", "D","E"};
		
		/*for(int i= 0; i<arr.length;i++)
		{
			System.out.println(arr[i]);
		}
		for(int i= 0; i<arr2.length;i++)
		{
			System.out.println(arr2[i]);
		}
		*/
		for(int i=0; i<arr.length;i++)
		{
			if(arr[i] % 2 == 0)
			{
				System.out.println(arr[i]);
				//break;
			}
			else
			{
				System.out.println(arr[i]+ "  is not multiple by 2");
			}
		}
		
	}

}
