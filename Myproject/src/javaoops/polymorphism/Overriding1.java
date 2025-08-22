package javaoops.polymorphism;

class A1{
	void add(int x, int y) {
		int res;
		res = x + y;
		System.out.println(res);
	}
}

class B1 extends A1{
	void add(int x, int y) {
		int res;
		res = x + y;
		System.out.println("Sum is : " + res);
	}
}

public class Overriding1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		A1 obj = new B1();
		obj.add(40, 30);

	}

}
