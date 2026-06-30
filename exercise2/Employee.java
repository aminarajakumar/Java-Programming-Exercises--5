package exercise2;
import java.util.*;
public class Employee {
	public static void main(String args[]) {
		ArrayList<String> emp= new ArrayList<String>();
		emp.add("Amina");
		emp.add("Sanshia");
		emp.add("Ayush");
		System.out.println("ArrayList: "+emp);
		emp.add(1,"Sowndarya");
		System.out.println("ArrayList after adding one name at a specific position: "+emp);
		emp.remove(3);
		System.out.println("ArrayList after removing one employee name: "+emp);
		if(emp.contains("Amina")) {
			System.out.println("Employee exists");
		}
		else {
			System.out.println("Employee do not exists");
		}

		System.out.println("Index: "+emp.indexOf("Sanshia"));
		emp.set(2,"Fameera");
		System.out.println("ArrayList after replacing: "+emp);
		System.out.println(emp.get(0));
		if(emp.isEmpty()) {
			System.out.println("ArrayList is empty");
		}
		else {
			System.out.println("ArrayList is not empty");
		}
		System.out.println("Total Number of Employees: "+emp.size());
		emp.clear();
		System.out.println("ArrayList after clearing all Employees: "+emp);
	}
}
