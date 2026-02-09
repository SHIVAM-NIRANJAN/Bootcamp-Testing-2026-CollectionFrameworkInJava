package com.coforge.List;
import java.util.LinkedList;

public class C_03_LinkedList {

	public static void main(String[] args) {
		LinkedList<Comparable> I = new LinkedList<>();
		I.add(100);
		I.add("Welcome");
		I.add(15.5);
		I.add('A');
		I.add(true);
		System.out.println(I);
		System.out.println("Number of element in Linked List : " +I.size());
		I.remove(1);
		System.out.println("After removing element from the LinkedList :" + I);
		I.add(2,"Python");
		System.out.println("After Insertion :" + I);
		System.out.println(I.get(2));
		I.set(2, "c#");
		System.out.println("After Replacing Element :" +I);
		System.out.println(I.contains("c#"));
		System.out.println(I.contains("c++"));
		System.out.println(I.isEmpty());
		System.out.println("Reading elemnet using for loop......");
		for(int i=0;i<I.size();i++) {
			System.out.println(I.get(i));
		}
		System.out.println("Reading elements using for .. each loop");
		for(Object e : I) {
			System.out.println(e);
		}
	}

}