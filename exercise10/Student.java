package exercise10;
import java.util.*;
class Student{
	int rollNo;
	String name;
	int mark;
	public Student(int rollNo,String name,int mark) {
		this.rollNo=rollNo;
		this.name=name;
		this.mark=mark;
	}
	public static void main(String args[]) {
		TreeSet<Student> s = new TreeSet<>(
			    (a, b) -> Integer.compare(a.mark, b.mark)
			);
		s.add(new Student(104,"Akshaya",89));
		s.add(new Student(105,"Amina",85));
		s.add(new Student(112,"Fameera",88));
		s.add(new Student(147,"Shanmugapriya",91));
		s.add(new Student(152,"Sowndarya",87));
		Iterator<Student> ref=s.iterator();
		while(ref.hasNext()) {
			Student s1=ref.next();
			System.out.println("Roll No: "+s1.rollNo+","+"Name: "+s1.name+","+"Mark: "+s1.mark);
		}
	}
}
