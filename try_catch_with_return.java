package Exception_handling;

public class try_catch_with_return {

	public static void main(String[] args) {
		
		System.out.println(test());
	}	
		@SuppressWarnings("finally")
		static int test()
		{
			try
			{
				return 10;
			}
			catch(Exception e)
			{
				return 20;
			}
			finally
			{
				return 30;
			}
		}	
}