import java.util.LinkedHashMap;
import java.util.Map;
import java.util.*;

public class DuplicateCharacters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		String str = "Pragrrammingg";
		Map <Character, Integer> map= new LinkedHashMap<>();
		
		for(char ch:str.toCharArray())
		{
			
			map.put(ch, map.getOrDefault(ch, 0) +1);
		}
		
		for (Map.Entry<Character, Integer> entry: map.entrySet())
			{
			
			if(entry.getValue()>1)
			{
				System.out.println(
						
						entry.getKey() + " - " + entry.getValue());
				
			}
		}
	}
}
	
