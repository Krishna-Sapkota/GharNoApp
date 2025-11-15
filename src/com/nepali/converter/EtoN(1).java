package com.nepali.converter;


import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Map;

public class EtoN {
	NumberConvert nc;
	Map<Integer, int[]> nepaliMap ;
	int startingEngYear;
	int startingEngMonth;
	int startingEngDay;
	int  dayOfWeek; // 1944/1/1 is Saturday
	
	int startingNepYear;
	int startingNepMonth;
	int startingNepDay;
	
	int engYear;
	int engMonth;
	int engDay;
	Calendar currentEngDate;
	Calendar baseEngDate;
	int nepYear;
	int nepMonth;
	int nepDay;
	long totalEngDaysCount;
	
	public EtoN(){
		nc=new NumberConvert();
	}
	public EtoN(String date){
		nc=new NumberConvert();
		setDate(date);
	}
	
	public void initCalendar(){
		nepaliMap= new HashMap<Integer, int[]>();
		nepaliMap.put(2000, new int[] { 0, 30,32,31,32,31,30,30,30,29,30,29,31 });
		nepaliMap.put(2001, new int[] { 0, 31,31,32,31,31,31,30,29,30,29,30,30 });
		nepaliMap.put(2002, new int[] { 0, 31,31,32,32,31,30,30,29,30,29,30,30 });
		nepaliMap.put(2003, new int[] { 0, 31,32,31,32,31,30,30,30,29,29,30,31 });
		nepaliMap.put(2004, new int[] { 0, 30,32,31,32,31,30,30,30,29,30,29,31 });
		nepaliMap.put(2005, new int[] { 0, 31,31,32,31,31,31,30,29,30,29,30,30 });
		nepaliMap.put(2006, new int[] { 0, 31,31,32,32,31,30,30,29,30,29,30,30 });
		nepaliMap.put(2007, new int[] { 0, 31,32,31,32,31,30,30,30,29,29,30,31 });
		nepaliMap.put(2008, new int[] { 0, 31,31,31,32,31,31,29,30,30,29,29,31 });
		nepaliMap.put(2009, new int[] { 0, 31,31,32,31,31,31,30,29,30,29,30,30 });
		nepaliMap.put(2010, new int[] { 0, 31,31,32,32,31,30,30,29,30,29,30,30 });
		nepaliMap.put(2011, new int[] { 0, 31,32,31,32,31,30,30,30,29,29,30,31 });
		nepaliMap.put(2012, new int[] { 0, 31,31,31,32,31,31,29,30,30,29,30,30 });
		nepaliMap.put(2013, new int[] { 0, 31,31,32,31,31,31,30,29,30,29,30,30 });
		nepaliMap.put(2014, new int[] { 0, 31,31,32,32,31,30,30,29,30,29,30,30 });
		nepaliMap.put(2015, new int[] { 0, 31,32,31,32,31,30,30,30,29,29,30,31 });
		nepaliMap.put(2016, new int[] { 0, 31,31,31,32,31,31,29,30,30,29,30,30 });
		nepaliMap.put(2017, new int[] { 0, 31,31,32,31,31,31,30,29,30,29,30,30 });
		nepaliMap.put(2018, new int[] { 0, 31,32,31,32,31,30,30,29,30,29,30,30 });
		nepaliMap.put(2019, new int[] { 0, 31,32,31,32,31,30,30,30,29,30,29,31 });
		nepaliMap.put(2020, new int[] { 0, 31,31,31,32,31,31,30,29,30,29,30,30 });
		nepaliMap.put(2021, new int[] { 0, 31,31,32,31,31,31,30,29,30,29,30,30 });
		nepaliMap.put(2022, new int[] { 0, 31,32,31,32,31,30,30,30,29,29,30,30 });
		nepaliMap.put(2023, new int[] { 0, 31,32,31,32,31,30,30,30,29,30,29,31 });
		nepaliMap.put(2024, new int[] { 0, 31,31,31,32,31,31,30,29,30,29,30,30 });
		nepaliMap.put(2025, new int[] { 0, 31,31,32,31,31,31,30,29,30,29,30,30 });
		nepaliMap.put(2026, new int[] { 0, 31,32,31,32,31,30,30,30,29,29,30,31 });
		nepaliMap.put(2027, new int[] { 0, 30,32,31,32,31,30,30,30,29,30,29,31 });
		nepaliMap.put(2028, new int[] { 0, 31,31,32,31,31,31,30,29,30,29,30,30 });
		nepaliMap.put(2029, new int[] { 0, 31,31,32,31,32,30,30,29,30,29,30,30 });
		nepaliMap.put(2030, new int[] { 0, 31,32,31,32,31,30,30,30,29,29,30,31 });
		nepaliMap.put(2031, new int[] { 0, 30,32,31,32,31,30,30,30,29,30,29,31 });
		nepaliMap.put(2032, new int[] { 0, 31,31,32,31,31,31,30,29,30,29,30,30 });
		nepaliMap.put(2033, new int[] { 0, 31,31,32,32,31,30,30,29,30,29,30,30 });
		nepaliMap.put(2034, new int[] { 0, 31,32,31,32,31,30,30,30,29,29,30,31 });
		nepaliMap.put(2035, new int[] { 0, 30,32,31,32,31,31,29,30,30,29,29,31 });
		nepaliMap.put(2036, new int[] { 0, 31,31,32,31,31,31,30,29,30,29,30,30 });
		nepaliMap.put(2037, new int[] { 0, 31,31,32,32,31,30,30,29,30,29,30,30 });
		nepaliMap.put(2038, new int[] { 0, 31,32,31,32,31,30,30,30,29,29,30,31 });
		nepaliMap.put(2039, new int[] { 0, 31,31,31,32,31,31,29,30,30,29,30,30 });
		nepaliMap.put(2040, new int[] { 0, 31,31,32,31,31,31,30,29,30,29,30,30 });
		nepaliMap.put(2041, new int[] { 0, 31,31,32,32,31,30,30,29,30,29,30,30 });
		nepaliMap.put(2042, new int[] { 0, 31,32,31,32,31,30,30,30,29,29,30,31 });
		nepaliMap.put(2043, new int[] { 0, 31,31,31,32,31,31,29,30,30,29,30,30 });
		nepaliMap.put(2044, new int[] { 0, 31,31,32,31,31,31,30,29,30,29,30,30 });
		nepaliMap.put(2045, new int[] { 0, 31,32,31,32,31,30,30,29,30,29,30,30 });
		nepaliMap.put(2046, new int[] { 0, 31,32,31,32,31,30,30,30,29,29,30,31 });
		nepaliMap.put(2047, new int[] { 0, 31,31,31,32,31,31,30,29,30,29,30,30 });
		nepaliMap.put(2048, new int[] { 0, 31,31,32,31,31,31,30,29,30,29,30,30 });
		nepaliMap.put(2049, new int[] { 0, 31,32,31,32,31,30,30,30,29,29,30,30 });
		nepaliMap.put(2050, new int[] { 0, 31,32,31,32,31,30,30,30,29,30,29,31 });
		nepaliMap.put(2051, new int[] { 0, 31,31,31,32,31,31,30,29,30,29,30,30 });
		nepaliMap.put(2052, new int[] { 0, 31,31,32,31,31,31,30,29,30,29,30,30 });
		nepaliMap.put(2053, new int[] { 0, 31,32,31,32,31,30,30,30,29,29,30,30 });
		nepaliMap.put(2054, new int[] { 0, 31,32,31,32,31,30,30,30,29,30,29,31 });
		nepaliMap.put(2055, new int[] { 0, 31,31,32,31,31,31,30,29,30,29,30,30 });
		nepaliMap.put(2056, new int[] { 0, 31,31,32,31,32,30,30,29,30,29,30,30 });
		nepaliMap.put(2057, new int[] { 0, 31,32,31,32,31,30,30,30,29,29,30,31 });
		nepaliMap.put(2058, new int[] { 0, 30,32,31,32,31,30,30,30,29,30,29,31 });
		nepaliMap.put(2059, new int[] { 0, 31,31,32,31,31,31,30,29,30,29,30,30 });
		nepaliMap.put(2060, new int[] { 0, 31,31,32,32,31,30,30,29,30,29,30,30 });
		nepaliMap.put(2061, new int[] { 0, 31,32,31,32,31,30,30,30,29,29,30,31 });
		nepaliMap.put(2062, new int[] { 0, 30,32,31,32,31,31,29,30,29,30,29,31 });
		nepaliMap.put(2063, new int[] { 0, 31,31,32,31,31,31,30,29,30,29,30,30 });
		nepaliMap.put(2064, new int[] { 0, 31,31,32,32,31,30,30,29,30,29,30,30 });
		nepaliMap.put(2065, new int[] { 0, 31,32,31,32,31,30,30,30,29,29,30,31 });
		nepaliMap.put(2066, new int[] { 0, 31,31,31,32,31,31,29,30,30,29,29,31 });
		nepaliMap.put(2067, new int[] { 0, 31,31,32,31,31,31,30,29,30,29,30,30 });
		nepaliMap.put(2068, new int[] { 0, 31,31,32,32,31,30,30,29,30,29,30,30 });
		nepaliMap.put(2069, new int[] { 0, 31,32,31,32,31,30,30,30,29,29,30,31 });
		nepaliMap.put(2070, new int[] { 0, 31,31,31,32,31,31,29,30,30,29,30,30 });
		nepaliMap.put(2071, new int[] { 0, 31,31,32,31,31,31,30,29,30,29,30,30 });
		nepaliMap.put(2072, new int[] { 0, 31, 32, 31, 32, 31, 30, 30, 29, 30, 29, 30, 30 });
		nepaliMap.put(2073, new int[] { 0, 31, 32, 31, 32, 31, 30, 30, 30, 29, 29, 30, 31 });
		nepaliMap.put(2074, new int[] { 0, 31, 31, 31, 32, 31, 31, 30, 29, 30, 29, 30, 30 });
		nepaliMap.put(2075, new int[] { 0, 31, 31, 32, 31, 31, 31, 30, 29, 30, 29, 30, 30 });
		nepaliMap.put(2076, new int[] { 0, 31, 32, 31, 32, 31, 30, 30, 30, 29, 29, 30, 30 });
		nepaliMap.put(2077, new int[] { 0, 31, 32, 31, 32, 31, 30, 30, 30, 29, 30, 29, 31 });
		nepaliMap.put(2078, new int[] { 0, 31, 31, 31, 32, 31, 31, 30, 29, 30, 29, 30, 30 });
		nepaliMap.put(2079, new int[] { 0, 31, 31, 32, 31, 31, 31, 30, 29, 30, 29, 30, 30 });
		nepaliMap.put(2080, new int[] { 0, 31, 32, 31, 32, 31, 30, 30, 30, 29, 29, 30, 30 });
		nepaliMap.put(2081, new int[] { 0, 31, 31, 32, 32, 31, 30, 30, 30, 29, 30, 30, 30 });
		nepaliMap.put(2082, new int[] { 0, 30, 32, 31, 32, 31, 30, 30, 30, 29, 30, 30, 30 });
		nepaliMap.put(2083, new int[] { 0, 31, 31, 32, 31, 31, 30, 30, 30, 29, 30, 30, 30 });
		nepaliMap.put(2084, new int[] { 0, 31, 31, 32, 31, 31, 30, 30, 30, 29, 30, 30, 30 });
		nepaliMap.put(2085, new int[] { 0, 31, 32, 31, 32, 30, 31, 30, 30, 29, 30, 30, 30 });
		nepaliMap.put(2086, new int[] { 0, 30, 32, 31, 32, 31, 30, 30, 30, 29, 30, 30, 30 });
		nepaliMap.put(2087, new int[] { 0, 31, 31, 32, 31, 31, 31, 30, 30, 29, 30, 30, 30 });
		nepaliMap.put(2088, new int[] { 0, 30, 31, 32, 32, 30, 31, 30, 30, 29, 30, 30, 30 });
		nepaliMap.put(2089, new int[] { 0, 30, 32, 31, 32, 31, 30, 30, 30, 29, 30, 30, 30 });
		nepaliMap.put(2090, new int[] { 0, 30, 32, 31, 32, 31, 30, 30, 30, 29, 30, 30, 30 });
		startingNepYear = 2000;
		startingNepMonth = 9;
		startingNepDay = 17;
		startingEngYear = 1944;
		startingEngMonth = 1;
		startingEngDay = 1;
		dayOfWeek = Calendar.SATURDAY; // 1944/1/1 is Saturday
		
		
		
		
		currentEngDate = new GregorianCalendar();
		currentEngDate.set(engYear, engMonth, engDay);
		baseEngDate= new GregorianCalendar();
		baseEngDate.set(startingEngYear, startingEngMonth, startingEngDay);
		totalEngDaysCount = daysBetween(baseEngDate, currentEngDate);
	}
	
	public void setDate(String date){
		DateFormat dFormat=new SimpleDateFormat("yy/MM/dd");
		java.util.Date conDate = null;
		try {
			conDate = dFormat.parse(date);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Calendar cal=Calendar.getInstance();
		cal.setTime(conDate);
		this.engYear=cal.get(Calendar.YEAR);
		this.engMonth=1+cal.get(Calendar.MONTH);
		this.engDay=cal.get(Calendar.DAY_OF_MONTH);
		initCalendar();
	}

	public long daysBetween(Calendar startDate, Calendar endDate) {
		// TODO Auto-generated method stub
			
		Calendar c = new GregorianCalendar();
	    c.setTime(endDate.getTime());

	    long year = c.get(Calendar.YEAR);
	    if (year < 1900 || year > 2099) {
	        throw new IllegalArgumentException("daysSince1900 - Date must be between 1900 and 2099");
	    }
	    year -= startDate.get(Calendar.YEAR);
	    long month = c.get(Calendar.MONTH) ;
	    long days = c.get(Calendar.DAY_OF_MONTH);

	    if (month < 3) {
	        month += 12;
	        year--;
	    }
	    long yearDays = (long) (year * 365.25);
	    long monthDays = (long) ((month + 1) * 30.61);

	    return (yearDays + monthDays + days - 63);
		/*Calendar date = (Calendar) startDate.clone();
	      long daysBtw = 0;
	      while (date.before(endDate)) {
	            date.add(Calendar.DAY_OF_MONTH, 1);
	            daysBtw++;
	      }
	      return daysBtw;*/
		
		
	}
	public String getTodayNepali(){
		java.util.Date td=new java.util.Date();
        java.sql.Date sqlTodayDate=new java.sql.Date(td.getTime());
        
        String td1=nc.getEString(sqlTodayDate.toString());
        setDate(td1);
        java.sql.Date todayDateValue=convert();
        return nc.getNString(todayDateValue.toString());
	}
	
	public java.sql.Date convert(){
		
		// initialize required Nepali date variables with starting Nepali date
		nepYear = startingNepYear;
		nepMonth = startingNepMonth;
		nepDay = startingNepDay;
		// decrement totalEngDaysCount until its value becomes 0
		while (totalEngDaysCount != 0) {

		      // getting the total number of days in month nepMonth in year nepYear    
		      int daysInIthMonth = nepaliMap.get(nepYear)[nepMonth];

		      nepDay++; // incrementing nepali day

		      if (nepDay > daysInIthMonth) {
		            nepMonth++;
		            nepDay = 1;
		      }
		      if (nepMonth > 12) {
		            nepYear++;
		            nepMonth = 1;
		      }

		      dayOfWeek++; // count the days in terms of 7 days
		      if (dayOfWeek > 7) {
		            dayOfWeek = 1;
		      }

		      totalEngDaysCount--;
		}
		
		String nDate=String.valueOf(nepYear)+"/"+String.valueOf(nepMonth)+"/"+String.valueOf(nepDay);
		 
		  DateFormat nepDateFormat=new SimpleDateFormat("yy/MM/dd");
		  	  
		  java.util.Date nepUDate = null;
		try {
			nepUDate = nepDateFormat.parse(nDate);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		  
		  Date nepDate=new Date(nepUDate.getTime());
		  return nepDate;	
		
	}
}
