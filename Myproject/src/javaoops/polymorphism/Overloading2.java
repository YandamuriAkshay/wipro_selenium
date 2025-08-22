package javaoops.polymorphism;

class Calculation1{
	void add(int x, int y) {
		int res;
		res = x + y;
		System.out.println(res);
	}
	 
	void add(double x, double y) {
		double res;
		res = x + y;
		System.out.println(res);
	}
}

public class Overloading2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Calculation1 obj = new Calculation1();
		obj.add(20.3, 10.6);
		obj.add(3, 7);

	}

}
