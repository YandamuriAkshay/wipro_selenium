package javaoops.inheritance;

class A3{
	String shape;
}

class B3 extends A3{
	void Circle() {
		shape = "circle";
		System.out.println("Shape is: " + shape);
	}
}

class C3 extends A3{
	void square() {
		shape = "square";
		System.out.println("Shape is: " + shape);
	}
}

class D3 extends A3{
	void rect() {
		shape = "rect";
		System.out.println("Shape is: " + shape);
	}
}


public class HierarchicalInhertance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		B3 objc = new B3();
		objc.Circle();
		
		C3 objb = new C3();
		objb.square();
		
		D3 objd = new D3();
		objd.rect();

	}

}
