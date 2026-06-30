package exercise5;
import java.util.*;
public class Bank {
	public static void main(String args[]) {
		Vector<Integer> id=new Vector<>();
		id.add(101);
		id.add(102);
		id.add(103);
		id.add(104);
		id.add(105);
		System.out.println("Transaction IDs: "+id);
		id.add(105);
		System.out.println("Transaction IDs with duplicates: "+id);
		System.out.println("Display all transaction IDs: "+id);
		System.out.println("Size of the vector: "+id.size());
		if(id.contains(104)) {
			System.out.println("ID is present");
		}
		else {
			System.out.println("ID is not present");
		}
	}
}
