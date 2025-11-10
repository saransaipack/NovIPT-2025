package com.Collection;
import java.util.LinkedList;
import java.util.List;

public class ArrayList {
public static void ArrayList() {
	List<Integer>listData=new LinkedList<Integer>();
	//add
	listData.add(10);
	listData.add(20);
	listData.add(30);
	listData.add(50);
	listData.add(60);
	listData.add(80);
	listData.add(20);
	System.out.println(listData);
	listData.add(2,5);
	System.out.println(listData);
//size
	int size=listData.size();
	System.out.println(size);
//get
	int get=listData.get(4);
	System.out.println(listData.get(5));
	System.out.println(get);
//set
	int set=listData.set(2, 15);
	System.out.println(listData);
//remove
	//listData.remove(2);
	//System.out.println(listData);
//contains
	boolean con=listData.contains(80);
	System.out.println(con);
	boolean c2=listData.contains(8000);
	System.out.println(c2);
	//isEmpty
	boolean c1=listData.isEmpty();
	System.out.println(c1);
	//clear
	System.out.println(listData);
	//index of
	int index=listData.indexOf(30);
	System.out.println(index);
	int index2=listData.lastIndexOf(20);
	System.out.println(index2);
	//sublist
	List<Integer>sublist=listData.subList(2,5);
	System.out.println(sublist);
	List<Integer>listData2=new LinkedList<>();
	listData2.add(2);
	listData2.add(null);
	listData2.add(5);
	listData2.addAll(listData);
	System.out.println(listData2);
//	listData2.removeAll(listData);
	listData2.retainAll(listData);
	listData.retainAll(listData2);
	System.out.println(listData);	//contain
	boolean a=listData2.contains(2);
	boolean b=listData.contains(20);
	boolean c=listData2.contains(10);
	System.out.println(a);
	System.out.println(b);
	System.out.println(c);

	
	
}
public static void main(String[]args) {
	ArrayList();
}
}
