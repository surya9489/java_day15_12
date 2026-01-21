package assignment_12;

import java.util.Set;
import java.util.HashSet;

public class EmployeeIDSet {

	public static void main(String[] args) 
	{
		
		//Create a set 
		Set <Integer> EmployeeID = new HashSet<>();
		
		//Add Employee Id's
		EmployeeID.add(1001);
		EmployeeID.add(1002);
		EmployeeID.add(1003);
		EmployeeID.add(1004);
		EmployeeID.add(1005);
		
		//Display the Employed id into the set
		System.out.println("EmployeeID in the Set: ");
		for(Integer i:EmployeeID)
		{
			System.out.println(i);
		}
		
	}

}
