
public class ChildDemo extends ParentDemo{
	
	String name="Playwright";

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChildDemo cd=new ChildDemo();
		cd.getString();
		cd.getData();
		
		

	}
	public void getString()
	{
	System.out.println(name);
	System.out.println(super.name);
	}
	
	public void getData()
	{
		super.getData();
		System.out.println("I am from ChildDemo");
		
		
	}

}
