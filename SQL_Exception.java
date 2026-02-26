package Exception_handling;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SQL_Exception {

	public static void main(String[] args) 
	{
		try
		{
			Connection con = DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/emp","root",""
					);
			System.out.println("Database connected");
		}
		catch(SQLException e)
		{
			System.out.println(e);
		}
	}

}
