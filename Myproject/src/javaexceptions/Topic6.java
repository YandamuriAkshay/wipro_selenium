package javaexceptions;

public class Topic6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// try with multiple catch
		try {
			String name = null;
			System.out.println(name.length());
		}catch(ArithmeticException ex) {
			System.out.println(ex.getMessage());
		}catch(NullPointerException ex) {
			System.out.println(ex.getMessage());
		}catch(Exception ex) {
			System.out.println(ex.getMessage());
		}

	}

}
