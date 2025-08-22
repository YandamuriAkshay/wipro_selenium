package javaarray;

public class Topic1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int marks[] = {80, 50, 70, 77, 82, 55, 78, 89};
		System.out.println("Length of array: " + marks.length);
		System.out.println("index number: " + marks[2]);
		
		// for displaying all elements of array
		for(int i = 0; i < marks.length; i++) {
			System.out.println(marks[i]);
		}
		System.out.println("--------------");
		
		// another method for displaying all elements of array
		for(int i : marks) { //-- for each loop
			System.out.println(i);
		}
	}
}

