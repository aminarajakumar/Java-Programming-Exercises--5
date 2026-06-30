package exercise8;
import java.util.*;
public class EmployeeId {
	public static void main(String args[]) {
		TreeSet<Integer> id=new TreeSet<Integer>();
		id.add(105);
		id.add(102);
		id.add(109);
		id.add(101);
		id.add(103);
		id.add(102);
		System.out.println("Employee IDs: "+id);
	}
}
