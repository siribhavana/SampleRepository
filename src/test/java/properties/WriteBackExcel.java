package properties;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Random;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class WriteBackExcel 
{
	@Test
	public void writeExcel() throws Exception
	{
		FileInputStream fis=new FileInputStream("./ExcelFiles/ts1.xlsx");
		Workbook workbook=WorkbookFactory.create(fis);
		Sheet sheet=workbook.getSheet("test1");
		Row row=sheet.getRow(0);
		Cell cell=row.createCell(4);
		cell.setCellType(CellType.STRING);
		cell.setCellValue("Hello_");
		FileOutputStream fos=new FileOutputStream("./ExcelFiles/ts1.xlsx");
		workbook.write(fos);
		fos.close();
		workbook.close();
	}
	@Test
	public void rand()
	{
		Random random=new Random();
		int r=random.nextInt(1000);
		System.out.println("random no:"+r);
	}
	@Test
	public void alphanumeric()
	{
		String alphanum="ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789abcdefghijklmnopqrstuvwxyz";
		int cnt=5;
		StringBuilder sb=new StringBuilder();
		for(int i=1;i<=cnt;i++)
		{
			int index=(int)(alphanum.length()*Math.random());
			sb.append(index);
		}
	}
}
