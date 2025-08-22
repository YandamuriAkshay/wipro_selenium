package javawrapperclass;

public class Topic1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Primitive data type
		int number;
		
		// integer wrapper type
		Integer number1;
		
		number1 = 200;
		// Auto boxing: converting primitive int to Integer Object
		
		number = number1;
		
		System.out.println("The primitive int number is: " + number);
		System.out.println("The Integer Object number1 is: " + number1);
	}

}
