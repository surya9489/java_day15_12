package assignment_12;

import java.util.LinkedList;

public class LinkedListInsert 
{

	public static void main(String[] args) 
	{
		//create a LinkedList
		LinkedList<String> ll= new LinkedList<>();
		
		
		//Add a Initial elements
		ll.add("B");
		ll.add("C");
		ll.add("D");
		ll.add("E");
		
		
		//Insert Element in the Beginning
		ll.addFirst("A");
		
		//Insert Element in the Last
		ll.addLast("F");
		
		
		System.out.println("LinkedList Elements: ");
		System.out.println(ll);
		
		
	}

}
