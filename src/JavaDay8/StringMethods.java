package JavaDay8;

import java.util.Arrays;

public class StringMethods {

	public static void main(String[] args) {
		String s="welcome";
		String s1="Java";
		String s2="hello";
		
		//length of a string
		//System.out.println(s.length());
		//System.out.println("welcome".length());
		
		//concat (join only 2 strings)
		//System.out.println(s+s1);
		System.out.println("Join strings:" + (s+s1));
		System.out.println(s.concat(s1).concat(s2));
		
		//without variables we can add the strings
		System.out.println("welcome"+"Java");
		System.out.println("welcome".concat("java"));
		
		//trim(remove spaces right and left side of string
		
		String a=   "good"   ;
		System.out.println(a.length());
		System.out.println(a.trim());
		
		//charAt written a char from a string based on string index
		System.out.println(s.charAt(3));
		
		//contains check particular string is a part of main string or not it returns true/false
		System.out.println(s.contains("wel"));//true
		
		//equals,equalsegnore case (comparing the strings)
		String s3="hello";
		String s4="hello";
		System.out.println(s3==s4);
		System.out.println(s3.equals(s4));
		System.out.println(s4.equalsIgnoreCase("Hello"));//case sentivite is different then we use this one
		
		//replace single character
		System.out.println(s3.replace('h','g'));
		
		//replace multiple character
		System.out.println(s3.replace("hello", "hii"));
		
		String b="abcacsg";
		b = b.replace('a', 'x');
		b = b.replace('c', 'd');
		System.out.println("After replacing: " + b);
		
		//substring -extract sustring from main string
		System.out.println(s4.substring(0, 2));
		
		//touppercase //tolowercase
		String c="Abc";
		System.out.println(c.toLowerCase());
		System.out.println(c.toUpperCase());
		
		//split -split staring into multiple parts based on delimeter
		String d="niru@gmail.com";
		String e[]=d.split("@");
		System.out.println(Arrays.toString(e));
		System.out.println(e[0]);
		System.out.println(e[1]);
		
		//EX  	n=$10,15,30				expected is remove $ and add 101530
		String n= "$10,15,30";
		System.out.println(n.replace("$",""));
		System.out.println(n.replace("$", "").replace(",", ""));
		
		
	}

}
