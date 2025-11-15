package com.nepali.converter;

import java.util.Locale;
import java.util.ResourceBundle;

public class I18N {
	String language;
	String country;
	Locale currentLocale;
	ResourceBundle UINames;
	
	public I18N(String language,String country,String langFile){
		this.language=language;
		this.country=country;
        currentLocale = new Locale(language, country);
        UINames = ResourceBundle.getBundle(langFile, currentLocale);
	}
	
	public String getUIName(String key){
		String UIName=UINames.getString(key);
		return UIName;
	}

}
