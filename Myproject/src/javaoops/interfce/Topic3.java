package javaoops.interfce;

interface I2{
	void add();
}

interface I3{
	void sub();
}

public class Topic3 implements I2, I3 {
	public void add() {
		System.out.println("Addition Function");
	}
	
	public void sub() {
		System.out.println("Subsraction Function");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Topic3 obj = new Topic3();
		obj.add();
		obj.sub();

	}

}
