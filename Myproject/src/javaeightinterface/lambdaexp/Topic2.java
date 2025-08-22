package javaeightinterface.lambdaexp;

interface ZeroParameter{
	void display();
}

public class Topic2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ZeroParameter obj = () -> System.out.println("HI");
		obj.display();

	}

}
