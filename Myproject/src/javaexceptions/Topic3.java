package javaexceptions;

public class Topic3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int nume = 20;
		int div = 0;
		try {
			int res =  nume / div;
			System.out.println(res);
		}catch(ArithmeticException ex) {
			System.out.println("Exception occured !!! divide by zero not allowed");
		}

	}

}
