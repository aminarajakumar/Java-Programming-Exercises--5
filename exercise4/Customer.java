package exercise4;
import java.util.*;
public class Customer {
	public static void main(String args[]) {
		LinkedList<String> c=new LinkedList<String>();
		c.add("Amina");
		c.add("Akshaya");
		c.add("Sowndarya");
		c.add("Fameera");
		System.out.println("Customer List: "+c);
		c.addFirst("Ayush");
		System.out.println("Customer List after adding a customer at first position: "+c);
		c.addLast("Sanshia");
		System.out.println("Customer List after adding a customer at last position: "+c);
		System.out.println("First Customer: "+c.get(0));
		System.out.println("Last Customer: "+c.get(c.size()-1));
		c.removeFirst();
		System.out.println("Customer List after removing first customer: "+c);
		c.removeLast();
		System.out.println("Customer List after removing last customer: "+c);
		if(c.contains("Sanshia")) {
			System.out.println("Customer found");
		}
		else {
			System.out.println("Customer not found");
		}
		System.out.println("Number of Customers: "+c.size());
		System.out.println("Customer List: "+c);
		
		
		
	}
}
