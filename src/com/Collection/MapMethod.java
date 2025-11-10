package com.Collection;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class MapMethod {
	
	public static void main(String[]args) {
		Map<String,Integer>mapData=new HashMap<>();
//put	
		mapData.put("Marks",80);
		mapData.put("Marks1",90);
		mapData.put("Marks2",95);
		mapData.put("Marks3",96);
		mapData.put("Marks4",94);
		mapData.put("Marks",100);
		System.out.println(mapData);	
//putall		
		Map<String,Integer>mapData2=new LinkedHashMap<>();
		mapData2.put("Marks5",80);
		mapData2.put("Marks6",90);
		mapData2.put("Marks7",95);
		mapData2.put("Marks8",96);
		mapData2.putAll(mapData);
		System.out.println(mapData2);
	//size
		int a=mapData2.size();
		System.out.println(a);
	//Containskey
		System.out.println(mapData2.containsKey("Marks"));
		System.out.println(mapData2.containsKey("Marks7"));
		System.out.println(mapData2.containsKey("Marks0"));
	//containsvalue
		System.out.println(mapData2.containsValue(95));
		System.out.println(mapData2.containsValue(80));
		System.out.println(mapData2.containsValue(82));
	//isEmpty
		System.out.println(mapData2.isEmpty());
		System.out.println(mapData.isEmpty());
	//clear
		//System.out.println(mapData.clear());
	Map<Integer,String>map=new TreeMap<>();	
	map.put(1,"Apple");
	map.put(2, "priya");
	System.out.println(map);
	//get
		String value=map.get(1);
		System.out.println(value);
		String value1=map.get(2);
		System.out.println(value1);
		Integer r=mapData2.get("Marks2");
		System.out.println(r);
		int q=mapData.get("Marks4");
		System.out.println(q);
//values
		System.out.println(map.values());
		System.out.println(mapData.values());
		System.out.println(mapData2.values());
//keyset
		System.out.println(map.keySet());
		System.out.println(mapData.keySet());
		System.out.println(mapData2.keySet());
//entryset
		System.out.println(map.entrySet());
		System.out.println(mapData.entrySet());
		System.out.println(mapData2.entrySet());
		System.out.println(mapData2.entrySet());
		System.out.println(mapData2.entrySet());
		
		
	}

}
