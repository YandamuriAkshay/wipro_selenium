package javacollections;

import java.util.*;

class Student{
	int rollNo;
	String name;
	
	Student(int rollNo, String name){
		this.rollNo = rollNo;
		this.name = name;
	}
	@Override
	public String toString() {
		return rollNo + " " + name;
	}
}

class SortByRoll implements Comparator<Student>{
	
	// Compare by roll number in ascending order
	
	@Override
	public int compare(Student o1, Student o2) {
		return o1.rollNo - o2.rollNo;
	}
}
public class ComparatorInterfaceDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Student> sObj = new ArrayList<>();
		sObj.add(new Student(111, "Kiran"));
		sObj.add(new Student(131, "Akshay"));
		sObj.add(new Student(121, "Ganesh"));
		sObj.add(new Student(101, "Kush"));
		
		Collections.sort(sObj, new SortByRoll());
		System.out.println("Sorted by Roll Number: ");
		
		Iterator<Student> itr = sObj.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		
	}

}
