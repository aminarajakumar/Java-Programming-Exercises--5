package exercise6;
import java.util.*;
public class RollNo {
	public static void main(String args[]) {
		HashSet<Integer> roll=new HashSet<Integer>();
		roll.add(101);
		roll.add(102);
		roll.add(103);
		roll.add(101);
		roll.add(104);
		roll.add(102);
		System.out.println("HashSet: "+roll);
	}
}
