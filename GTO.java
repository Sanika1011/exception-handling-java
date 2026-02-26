package Exception_handling;

public class GTO {

	public static void main(String[] args) {
		try
		{
			int a = 10/0;
			System.out.println("A");
		}
		catch(Exception e)
		{
			//System.out.println("B");
			System.out.println(e);
			int b = 10/0;
		}
		finally
		{
			System.out.println("C");
		}
		System.out.println("D");

	}

}
