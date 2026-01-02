package com.crm.FileUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class ExcelUtility 
{
	
	public void excel(String sheetName,int rowNum,int cellNum) throws Exception
	{
		FileInputStream fis=new FileInputStream("./ExcelFiles/ts1.xlsx");
		Workbook workbook=WorkbookFactory.create(fis);
		Sheet sheet=workbook.getSheet(sheetName);
		Row row=sheet.getRow(rowNum);
		Cell cell=row.getCell(cellNum);
		String data=cell.getStringCellValue();
		System.out.println(data);
	}
	
	public int getRowCount(String sheetName) throws Exception
	{
		FileInputStream fis=new FileInputStream("./ExcelFiles/ts1.xlsx");
		Workbook workbook=WorkbookFactory.create(fis);
		Sheet sheet=workbook.getSheet(sheetName);
		int row=sheet.getLastRowNum();
		return row;
	}

	public void writeBackToFile(String sheetName,int rowNum,int cellNum,String data) throws Exception
	{
		FileInputStream fis=new FileInputStream("./ExcelFiles/ts1.xlsx");
		Workbook workbook=WorkbookFactory.create(fis);
		Sheet sheet=workbook.getSheet(sheetName);
		Row row=sheet.getRow(rowNum);
		Cell cell=row.createCell(cellNum);
		cell.setCellType(CellType.STRING);
		cell.setCellValue(data);
		FileOutputStream fos=new FileOutputStream("./ExcelFiles/ts1.xlsx");
		workbook.write(fos);
		workbook.close();
		fos.close();
	}
}
