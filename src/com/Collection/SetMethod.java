package com.Collection;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class SetMethod {
	public static void main(String[]args) {
		Set<Integer>setData=new HashSet<>();
		//add
		setData.add(50);
		setData.add(60);
		setData.add(40);
		setData.add(100);
		System.out.println(setData);
		Set<String>setData2=new LinkedHashSet<>();
		setData2.add("saranya");
		setData2.add("shivanya");
		setData2.add("vasanth");
		System.out.println(setData2);
		Set<String>setData3=new LinkedHashSet<>();
		setData3.add("balaji");
		setData3.add("shivaragav");
		setData3.add("vasanth");
		setData2.addAll(setData3);
		System.out.println(setData2);//vasanth not print
	//size
		int a=setData.size();
		System.out.println(a);
	//is empty
		System.out.println(setData2.isEmpty());//or
		boolean b=setData2.isEmpty();
		System.out.println(b);
	//remove
		setData.remove(50);
		System.out.println(setData);  //or
		setData2.remove("saranya");
		System.out.println(setData2);
		//clear
	//	setData.clear();
		//System.out.println(setData); 
	//contains
	boolean c=setData2.contains("velan");
	System.out.println(c);
	boolean d=setData.contains(50);
	System.out.println(setData.contains(60));
	//containsall
	boolean e=setData2.containsAll(setData3);
	System.out.println(e);
	System.out.println(setData2);
	//clearall
	setData2.removeAll(setData3);
	System.out.println(setData2);
	}
	

}
