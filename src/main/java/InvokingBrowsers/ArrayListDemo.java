package InvokingBrowsers;

import java.util.ArrayList;
import java.util.Arrays;

import com.sun.tools.javac.util.List;

public class ArrayListDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		ArrayList<String> a= new ArrayList<String>();
		
		a.add("Nava");
		a.add("Smith");
		a.add("Novel");
		a.add("Nest");
		System.out.println(a);
		System.out.println(a.get(3));
		
		System.out.println("-------------");
		
		for(int i=0; i<a.size();i++)
		{
			System.out.println(a.get(i));
		}
		
		System.out.println("################");
		
		for (String val:a)
		{
			System.out.println(val);
		}
		
		System.out.println((a.contains("Selenium")));
		
		// converting array to arraylist
		String[] name= {"India", "UK", "USA", "Aus"};
	 java.util.List<String> nameArrayList=Arrays.asList(name);
	System.out.println(nameArrayList.contains("USA"));

	}

}
