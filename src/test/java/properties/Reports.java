package properties;

import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Reports 
{
	@Test
	public void reportCheck()
	{
		String time=new Date().toString().replace(" ", "_").replace(":", "_");
		ExtentSparkReporter spark=new ExtentSparkReporter("./AdvanceReport/report_"+time+"");
		spark.config().setDocumentTitle("Report on app");
		spark.config().setReportName("CRM application");
		spark.config().setTheme(Theme.DARK);
		ExtentReports report=new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "Windows-11");
		WebDriver driver=new ChromeDriver();
		driver.get("http://49.249.28.218:8888/index.php?action=Login&module=Users");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		TakesScreenshot ts=(TakesScreenshot)driver;
		String srcfile=ts.getScreenshotAs(OutputType.BASE64);
		ExtentTest test=report.createTest("reportCheck");
		test.log(Status.INFO,"hello guys");
		System.out.println("Report done successfully");
		if("HDFqwer".equals("HDFC"))
		{
			test.log(Status.INFO, "Contact created successfully");
		}
		else
		{
			test.addScreenCaptureFromBase64String(srcfile,"ErrorFile");
		}
		report.flush();
	}
}
