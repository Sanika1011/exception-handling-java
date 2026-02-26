package Exception_handling;

public class Finally_keywrd {

	public static void main(String[] args) 
	{
		String s1 = null;
		try
		{
			System.out.println(s1.length());
		}
		catch(ArithmeticException e)
		{
			System.out.println(e);
		}
		catch(NullPointerException e)
		{
			System.out.println(e);
		}
		finally
		{
			System.out.println("Hello!..from finally");
			int n1 = 20;
			System.out.println(n1*n1);
		}
	}
}