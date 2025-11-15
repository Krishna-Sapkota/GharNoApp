package com.nepali.converter;

import java.util.HashMap;

public class NumberConvert {
HashMap<String,String> ntoe;
HashMap<String, String> eton;

public NumberConvert()
{
	ntoe=new HashMap<String, String>();
	eton=new HashMap<String,String>();
	ntoe.put(new String("०"),new String("0"));
	ntoe.put(new String("१"),new String("1"));
	ntoe.put(new String("२"),new String("2"));
	ntoe.put(new String("३"),new String("3"));
	ntoe.put(new String("४"),new String("4"));
	ntoe.put(new String("५"),new String("5"));
	ntoe.put(new String("६"),new String("6"));
	ntoe.put(new String("७"),new String("7"));
	ntoe.put(new String("८"),new String("8"));
	ntoe.put(new String("९"),new String("9"));
	ntoe.put(new String("।"),new String("/"));
	ntoe.put(new String("-"),new String("/"));
	ntoe.put(new String("."),new String("."));

	
	ntoe.put(new String("0"),new String("0"));
	ntoe.put(new String("1"),new String("1"));
	ntoe.put(new String("2"),new String("2"));
	ntoe.put(new String("3"),new String("3"));
	ntoe.put(new String("4"),new String("4"));
	ntoe.put(new String("5"),new String("5"));
	ntoe.put(new String("6"),new String("6"));
	ntoe.put(new String("7"),new String("7"));
	ntoe.put(new String("8"),new String("8"));
	ntoe.put(new String("9"),new String("9"));
	ntoe.put(new String("-"),new String("/"));
	ntoe.put(new String("/"),new String("/"));
	ntoe.put(new String("."),new String("."));

	eton.put(new String("0"),new String("०"));
	eton.put(new String("1"),new String("१"));
	eton.put(new String("2"),new String("२"));
	eton.put(new String("3"),new String("३"));
	eton.put(new String("4"),new String("४"));
	eton.put(new String("5"),new String("५"));
	eton.put(new String("6"),new String("६"));
	eton.put(new String("7"),new String("७"));
	eton.put(new String("8"),new String("८"));
	eton.put(new String("9"),new String("९"));
	eton.put(new String("/"),new String("/"));
	eton.put(new String("-"),new String("/"));
	eton.put(new String("."),new String("."));

	
	eton.put(new String("०"),new String("०"));
	eton.put(new String("१"),new String("१"));
	eton.put(new String("२"),new String("२"));
	eton.put(new String("३"),new String("३"));
	eton.put(new String("४"),new String("४"));
	eton.put(new String("५"),new String("५"));
	eton.put(new String("६"),new String("६"));
	eton.put(new String("७"),new String("७"));
	eton.put(new String("८"),new String("८"));
	eton.put(new String("९"),new String("९"));
	eton.put(new String("-"),new String("/"));
	eton.put(new String("."),new String("."));

	

	
}

public String getEnglish(String ne){
	return ntoe.get(new String(ne));
}

public String getNepali(String en){
	return eton.get(new String(en));
}

public String getEString(String neStr){
	String numberStr=new String();
	int c=neStr.length();
	int i;
	for(i=0;i<c;i++)
		numberStr=numberStr+getEnglish(Character.toString(neStr.charAt(i)));
    return numberStr.trim();
}

public String getNString(String enStr){
	String numberStr=new String();
	int c=enStr.length();
	int i;
	for(i=0;i<c;i++)
		numberStr=numberStr+this.getNepali(Character.toString(enStr.charAt(i)));
	return numberStr;	
}

}
