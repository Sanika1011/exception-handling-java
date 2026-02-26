package Exception_handling;

import java.util.Scanner;

public class Throw_keyword {

	public static void main(String[] args) 
	{
		Scanner sc =new Scanner(System.in);
		
		try
		{
			System.out.println("Enter number:");
			int num = sc.nextInt();
			if(num<0)
			{
				throw new Exception("number is negative exception...");
			}
			else
			{
				System.out.println("number is valid..");
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		
		System.out.println("code continued becoz exception is handled");
	}

}
