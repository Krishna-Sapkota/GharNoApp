package com.nepali.converter;

public class NumberValidator {
	
	public static boolean isNumeric(String str){
		if(str.matches("^\\d+$"))
			return true;
		return false;
			
	}
	

}
