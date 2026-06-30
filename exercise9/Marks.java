package exercise9;
import java.util.*;
public class Marks {
	public static void main(String args[]) {
		TreeSet<Integer> marks=new TreeSet<Integer>();
		marks.add(88);
		marks.add(75);
		marks.add(90);
		marks.add(78);
		marks.add(91);
		marks.add(82);
		System.out.println("Marks in sorted order: "+marks);
		System.out.println("Marks in descending order: "+marks.descendingSet());
		System.out.println("First Mark: "+marks.first());
		System.out.println("Last Mark: "+marks.last());
		if(marks.contains(87)) {
			System.out.println("Mark exists");
		}
		else {
			System.out.println("Mark doesn't exists");
		}
		System.out.println("Marks less than 80: "+marks.lower(80));
		System.out.println("Marks greater than or equal to 85: "+marks.tailSet(85));
		marks.remove(88);
		System.out.println("Marks after removing 88: "+marks);
		System.out.println("Total number of marks: "+marks.size());
	}
}
