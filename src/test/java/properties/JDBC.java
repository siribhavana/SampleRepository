package properties;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.testng.annotations.Test;

import com.mysql.cj.jdbc.Driver;

public class JDBC
{
	@Test
	public void Jdbc1() throws Exception
	{
		Driver driver=new Driver();
		DriverManager.registerDriver(driver);
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/m16_hibernate","root","root");
		Statement statement=conn.createStatement();
		ResultSet resultset=statement.executeQuery("select * from customerdetails");
		while(resultset.next())
		{
			System.out.println(resultset.getString(1));
		}
	}
	@Test
	public void Jdbc2() throws Exception
	{
		Driver driver=new Driver();
		DriverManager.registerDriver(driver);
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/m16_hibernate","root","root");
		Statement statement=conn.createStatement();
		int resultset=statement.executeUpdate("insert into customerdetails values(1,987654,'lakestore','lake@gmail.com',9876543219,'lake',5)");
		System.out.println(resultset);
	}
}
