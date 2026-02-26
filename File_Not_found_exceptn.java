package Exception_handling;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class File_Not_found_exceptn {

	public static void main(String[] args) 
	{
		try
		{
			FileReader fr = new FileReader("C:\\Users\\Sanika\\Downloads\\hef_core_java\\java_project\\src\\Exception_handling\\sanika.txt");
			BufferedReader br = new BufferedReader(fr);
			String content;
			while((content=br.readLine())!=null)
			{
				System.out.println(content);
			}
		}
		catch(FileNotFoundException e)
		{
			System.out.println(e);
		}
		catch(IOException e)
		{
			System.out.println(e);
		}
		finally
		{
			System.out.println("finally block....");
		}			
	}
}
