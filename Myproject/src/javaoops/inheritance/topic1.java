package javaoops.inheritance;

class A{
	int num1 = 10;
}

class B extends A{
	int num2 = 20;
	int res;
	void addition() {
		res = num1 + num2;
		System.out.println(res);
	}
}

public class topic1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		B o = new B();
		o.addition();
	}
}
