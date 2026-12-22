import java.util.ArrayList;

public class Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr = new int[6];
		arr[0]= 32;
		arr[1]=45;
		arr[2]=78;
		arr[3]=74;
		arr[4]=61;
		arr[5]=69;
		
		
	//	int[] arr2= {34,45,55,99,77,33,22};
		
		for (int i=0; i<arr.length;i++)
		{
			if(arr[i] % 2== 0) 
			{
			System.out.println(arr[i]);
			//break;
			}
			else
			{
				System.out.println(arr[i]   + "   is not multiple by two");
			}
		}
		
		String[] S1= {"ABD", "MSD", "vk", "Ro"};
		/*for (int i =0; i<S1.length;i++)
		{
			System.out.println(S1[i]);
			
		}*/
		
		for(String s:S1) {
			System.out.println(s);
		}
		ArrayList<String> a= new ArrayList<String>();
		a.add("KL");
		a.add("Sam");
		a.add("smith");
		a.add("Mitch");
		a.add("Hulk"); 
		a.add("Starc");
		a.add("Mehela");
		for(int i=0; i<a.size();i++)
		{
			System.out.println(a.get(i));
		}
		System.out.println(a.contains("Nava"));
		//System.out.println(a.get(1));
		
		String m= "Navnath Lohar";
		for (int i=m.length()-1;i>=0;i--)
		{
			System.out.println(m.charAt(i));
		}

	}

}
