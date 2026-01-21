package assignment_12;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

	public class IterateSetUsingIterator 
	{
	    public static void main(String[] args) 
	    {

	        // Create a Set
	        Set<String> set = new HashSet<>();

	        // Add elements to the Set
	        set.add("Apple");
	        set.add("Banana");
	        set.add("Orange");

	        // Get Iterator from Set
	        Iterator<String> iterator = set.iterator();

	        // Iterate through the Set using Iterator
	        while (iterator.hasNext()) 
	        {
	            String element = iterator.next();
	            System.out.println(element);
	        }
	    }
	}
