package com.bank.Utility;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.stereotype.Controller;

@Controller
public class DateTimeUtility
{
	public String getCurrentDate()
	{
		LocalDate localdate=LocalDate.now();
		System.out.println(localdate);
		StringBuffer br=new StringBuffer();
		br.append(localdate.getDayOfMonth());
		br.append("-");
		br.append(localdate.getMonthValue());
		br.append("-");
		br.append(localdate.getYear());
		return br.toString();
		
	}
	public String getCurrentTime()
	{
		LocalTime localTime=LocalTime.now();
//		System.out.println(localTime);
		String x="AM";
		int h=localTime.getHour();
		if(h>=12)
		{
			if(h>12)
				h-=12;
			x="PM";
		}
		StringBuffer br=new StringBuffer();
		br.append(h);
		br.append(":");
		br.append(localTime.getMinute());
		br.append(":");
		br.append(localTime.getSecond());
		br.append(" "+x);
		return br.toString();
	}
}
