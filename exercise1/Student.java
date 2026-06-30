package exercise1;
import java.util.*;
public class Student {
	public static void main(String[] args) {
		ArrayList<String> stu=new ArrayList<String>();
		stu.add("Amina");
		stu.add("Sanshia");
		stu.add("Sowndarya");
		stu.add("Fameera");
		stu.add("Akshaya");
		System.out.println(stu);
		stu.add("Sowndarya");
		stu.add(null);
		System.out.println(stu);
		System.out.println("ArrayList Size: "+stu.size());
	}
}
