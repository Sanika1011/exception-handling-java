package Exception_handling;

public class Interrupted_Exception {

	public static void main(String[] args) {
		
		try 
		{
			System.out.println("Welcome");
			Thread.sleep(3000);
			System.out.println("Hello");
		}
		catch (InterruptedException e) 
		{
			System.out.println(e);
			e.printStackTrace();
		}

	}

}
