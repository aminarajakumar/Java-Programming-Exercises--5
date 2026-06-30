package exercise7;
import java.util.*;
public class Registration {
	public static void main(String args[]) {
		LinkedHashSet<Integer> reg=new LinkedHashSet<Integer>();
		reg.add(104);
		reg.add(105);
		reg.add(112);
		reg.add(152);
		reg.add(104);
		reg.add(112);
		reg.add(152);
		System.out.println("LinkedHashSet: "+reg);
	}
}
