package Exception_handling;

import java.util.Scanner;

class Sanika extends Exception
{
	Sanika(String s)
	{
		super(s);
	}
}

public class Custom_exception_class {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		try
		{
			System.out.println("enter age:");
			int age = sc.nextInt();
			if(age<18)
			{
				throw new Sanika("age is not valid for voting..");
			}
			else
			{
				System.out.println("age is valid....");
			}
		}
		catch(Sanika e)
		{
			System.out.println(e);
		}
	}

}
