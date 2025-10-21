package sujit;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;

public class qq4 {
public static void main(String args[]) {
//	ArrayList
	ArrayList<String>aa=new ArrayList<String>();
	aa.add("sujit");
	aa.add("jagan");
	aa.add("rudra");
	aa.add("sujit");
	
	System.out.println("Output of ArrayList");
	for(String a:aa) {
		System.out.println(a);
	}
	
//	LinkedList
	LinkedList<Integer> ll=new LinkedList<Integer>();
	ll.add(1);
	ll.add(2);
	ll.add(3);
	ll.add(4);
	ll.add(5);
	ll.add(1);
	
	System.out.println("Output of LinkedList");
	for(Integer a:ll) {
		System.out.println(a);
	}
//	HashSet
	HashSet<Integer>ss=new HashSet<Integer>();
	ss.add(1);
	ss.add(3);
	ss.add(2);
	ss.add(5);
	ss.add(4);
	ss.add(2);
	ss.add(1);
	
	System.out.println("Output of HashSet");
	for(Integer a:ss) {
		System.out.println(a);
	}
	
}}
