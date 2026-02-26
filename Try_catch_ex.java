package Exception_handling;

public class Try_catch_ex {

	public static void main(String[] args) {
		int n1=10;
		int n2=0;

		try
		{
			System.out.println(n1/n2);
		}
		catch(ArithmeticException e)
		{
			e.printStackTrace();
			System.out.println(e.getMessage());
			System.out.println(e.toString());
			System.out.println(e);
		}
		
		System.out.println("Hello");
		System.out.println(n1+n2);
	}

}
