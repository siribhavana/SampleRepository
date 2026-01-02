package com.crm.WebDriverUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility 
{
	public int randomval()
	{
		Random rand=new Random();
		int r=rand.nextInt(1000);
		return r;
	}
	public void alphanumeric()
	{
		String alphanum="ABCEDFGHIJKLMNOPQRSTUVWXYZ0123456789abcdefghijklmnopqrstuvwxyz";
		int cnt=5;
		StringBuilder sb=new StringBuilder();
		for(int i=1;i<=cnt;i++)
		{
			int index=(int)(alphanum.length()*Math.random());
			sb.append(index);
		}
	}
	public String dateObj(int days)
	{
		Date date=new Date();
		SimpleDateFormat sim=new SimpleDateFormat("yyyy-MM-dd");
		sim.format(date);
		Calendar cal=sim.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH, days);
		String enddate=sim.format(cal.getTime());
		return enddate;
	}
	public String dateObj()
	{
		Date date=new Date();
		SimpleDateFormat sim=new SimpleDateFormat("yyyy-MM-dd");
		String startdate=sim.format(date);
		return startdate;
	}
}
