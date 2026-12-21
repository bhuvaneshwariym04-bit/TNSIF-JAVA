package org.tnsif.cg.c2tc.collections;

import java.util.LinkedList;

public class LinkedListDemo {
	public static void main(String[] args) {
		LinkedList <String> histroy= new LinkedList<>();
		histroy.add("google.com");
		histroy.add("youtube.com");
		histroy.addFirst("Home");
		histroy.addLast("gmail.com");
		System.out.println("List :" + histroy);
		System.out.println("First:"+ histroy.getFirst());
		System.out.println("First:"+ histroy.getLast());
		histroy.removeFirst();
		histroy.removeLast();
		System.out.println("After remove:"+ histroy);
		
	}

}
