package javaoops.inheritance;

class A4{
	double pi = 3.14;
}

class B4 extends A4{
	void area_of_circle() {
		double res;
		res = 2 * pi * 5;
		System.out.println("Area of circle : " + res);
	}
}

class C4 extends A4{
	void surface_area_of_sphere() {
		double res;
		res = 4 * pi * 5;
		System.out.println("Area of Shpere : " + res);
	}
}

class D4 extends C4{
	
}

public class HybridInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		D4 obj = new D4();
		B4 obj1 = new B4();
		obj1.area_of_circle();
		obj.surface_area_of_sphere();
		

	}

}
