package javaoops.polymorphism;

class Calculation{
	void add(int x, int y) {
		int res;
		res = x + y;
		System.out.println("Sum is :" + res);
	}
	
	void add(int x, int y, int z) {
		int res;
		res = x + y + z;
		System.out.println("Sum is :" + res);
	}
}

public class Overloading1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Calculation obj = new Calculation();
		obj.add(20, 40);
		obj.add(30, 50, 40);

	}

}
