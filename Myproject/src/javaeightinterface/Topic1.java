package javaeightinterface;

interface I2{
	void m2();
	
	default void log(String msg) {
		System.out.println("I2 log:: " + msg);
	}
}

public class Topic1 implements I2 {
	public void m () {
		System.out.println("method() invoked !!!");
	}
	public void m2() {
		System.out.println("method() invoked ");
	}
	
	@Override
	public void log(String str) {
		System.out.println("Sample2 log ::" + str);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Topic1 obj = new Topic1();
		obj.m();
		obj.m2();
		obj.log("Start from a Topic1 program");

	}

}
