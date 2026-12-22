package InvokingBrowsers;

public class SplittedString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String var= "Navnath Lohar Savarde";
		String[] splittedstring=var.split(" ");
		
		System.out.println(splittedstring[0]);
		System.out.println(splittedstring[1]);
		System.out.println(splittedstring[2]);
		
		
		for (int i=0; i<var.length(); i++)
		{
			System.out.println(var.charAt(i));
		}
		
		System.out.println("now print the reverse string");
		
		for(int i=var.length()-1; i>=0;i--)
		{
			System.out.println(var.charAt(i));
		}
		
	}

}
