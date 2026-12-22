import java.util.ArrayList;

public class ArrayListExamples
{

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		ArrayList<String>arr= new ArrayList<String>();
		arr.add("Selenium");
		arr.add("Navnath");
		arr.add("Real scenarios");
		arr.add("India");
		System.out.println(arr.get(3));
		
		for(int i=0; i<arr.size(); i++)
		{
			System.out.println(arr.get(i));
		}
		
		System.out.println(arr.contains("Navnath"));
		
		String s= "Navnath Tanaji Lohar";
		
		for (int i=s.length()-1;i>=0;i--)
		{
			System.out.println(s.charAt(i));
		}
		
	}

}
