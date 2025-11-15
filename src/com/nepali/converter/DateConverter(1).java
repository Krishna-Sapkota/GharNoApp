package com.nepali.converter;

public class DateConverter {
	static EtoNConverter eton;
	static NumberConvert nc;
	static String[] nepMonth={null,"वैशाख","जेष्ठ","आषाढ","श्रावण","भाद्र","आश्विन","कार्तिक ","मंसिर","पौष","माघ","फाल्गुण","चैत्र"};
	DateConverter(){
		
	}
	
	public static String convertToNepali(String engDate){
		eton=new EtoNConverter(engDate.replace('-', '/'));
		nc=new NumberConvert();
		return eton.convert().toString();
		
		
	}
	
	public static String getFullNepaliDate(String engDate){
	String date=convertToNepali(engDate);
	String nm=date.substring(5, 7);
	String ye=nc.getNString(date.substring(0,4));
	String da=nc.getNString(date.substring(8,10));		
	int num=Integer.parseInt(nm);
	String nepMo=nepMonth[num];
	String fDate=ye+" "+nepMo+" "+da;
	return fDate;
	
	
	
	}
	
	
}
