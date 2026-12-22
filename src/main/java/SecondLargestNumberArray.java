
public class SecondLargestNumberArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 
		int [] arr= {20,30,40,50,60,70};
		int first= Integer.MIN_VALUE;
		int second= Integer.MIN_VALUE;
		
		for(int num:arr)
		{
			
			if(num>first)
			{
				second=first;
				first=num;
			}
			else if(num>second &&num!=second)
			{
				second=num;
			}
		}
		System.out.println("2nd largest number  "+second);
	}

}
