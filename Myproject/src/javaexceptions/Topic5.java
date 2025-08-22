package javaexceptions;

public class Topic5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int marks[] = {50, 60, 70, 80, 89, 90};
		System.out.println("Begin");
		try {
			System.out.println(marks[6]);
		}catch(ArrayIndexOutOfBoundsException ex) {
			System.out.println("ArrayIndexOutOfBoundsException occured !!!");
		}
		System.out.println("End");

	}

}
