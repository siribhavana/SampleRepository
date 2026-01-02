package properties;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProvider1
{
	@DataProvider
	public Object[][] dp()
	{
		Object[][] obj=new Object[3][2];
		obj[0][0]="hello";
		obj[0][1]="everyone";
		obj[1][0]="hai";
		obj[1][1]="guys";
		obj[2][0]="Welcome";
		obj[2][1]="aliens";
		return obj;
	}
	@Test(dataProvider="dp")
	public void dpr(String fn,String ln)
	{
		System.out.println(fn+" "+ln);
	}
}
