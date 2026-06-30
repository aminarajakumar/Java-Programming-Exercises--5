package exercise3;
import java.util.*;
public class Product {
	public static void main(String args[]) {
		LinkedList<String> p=new LinkedList<String>();
		p.add("Laptop");
		p.add("Mobile Phone");
		p.add("Tablet");
		System.out.println("LinkedList: "+p);
		p.add(0,"Television");
		System.out.println("LinkedList after adding product at the beginning: "+p);
		p.add(p.size(),"Projector");
		System.out.println("LinkedList after adding product at the end: "+p);
		p.remove(0);
		System.out.println("LinkedList after removing first product: "+p);
		p.remove(p.size()-1);
		System.out.println("LinkedList after removing last product: "+p);
		System.out.println("LinkedList display: "+p);
	}
}
