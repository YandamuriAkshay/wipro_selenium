package javaoops.inheritance;

class A1{
	int x = 10;
}

class B1 extends A1{
	int y = 20;
}

class C1 extends B1{
	int z = 30;
	void add() {
		int res;
		res = x + y + z;
		System.out.println("Sum is: "+ res);
	}
}
public class topic2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		C1 obj = new C1();
		obj.add();

	}

}
