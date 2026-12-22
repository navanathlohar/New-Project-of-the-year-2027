package InvokingBrowsers;

public class Demo01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Demo d= new Demo();
		System.out.println(d.getData());
		
		System.out.println(getDrive());

	}
	
	public static int getDrive()
	{
		System.out.println("I am from same method only");
		return 5;
		
	}

}
