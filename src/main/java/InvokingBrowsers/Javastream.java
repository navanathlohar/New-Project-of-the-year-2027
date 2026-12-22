package InvokingBrowsers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.jar.Attributes.Name;
import java.util.stream.Stream;

import org.apache.commons.compress.archivers.zip.ZipArchiveEntry.NameSource;
import org.junit.Test;

public class Javastream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("Good evening");
		Javastream js=new Javastream();
		js.demo();
		
		
	}
	@Test
	public void demo()
	{
		
		/*ArrayList<String> name=new ArrayList<String>();
		name.add("Rahu");
		name.add("Sachin");
		name.add("Abhishek");
		name.add("Sura");
		name.add("Raina");
		name.add("Sunita");*/
		
		List<String> name=Arrays.asList("Rahu","Sachin","Abhishek","Sura", "Raina","Sunita");
		
		//starts with s
		Long c=name.stream().filter(s->s.startsWith("S")).count();
		System.out.println(c);
		
		//length more than 4 char
		name.stream().filter(s->s.length()>4).forEach(s->System.out.println(s));
		
		//last a waord needs to be in upper case
		name.stream().filter(s->s.endsWith("a")).map(s->s.toUpperCase()).forEach(s->System.out.println(s));
		
		//sorted which starts with "S"
		List<String> names=Arrays.asList("Rahu","Sachin","Abhishek","Sura", "Raina","Sunita");
		names.stream().filter(s->s.startsWith("S")).map(s->s.toUpperCase()).forEach(s->System.out.println(s));
		
		//Concat string and check if any match
		List<String> names1=Arrays.asList("Adam","Zampa","Abh","Shweta", "Rakul","Snehal");
		Stream<String> newStream=Stream.concat(name.stream(), names1.stream());
		
		boolean flag=newStream.anyMatch(s->s.equalsIgnoreCase("Zazmpa"));
		System.out.println(flag);
		
		//print unique numbers
		List<Integer> values=Arrays.asList(2,4,5,7,7,4,2,2,9,10,11,5,17);
		values.stream().distinct().forEach(s->System.out.println(s));
		
		
		
	}

}
