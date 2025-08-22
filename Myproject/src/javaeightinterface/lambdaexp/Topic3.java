package javaeightinterface.lambdaexp;

@FunctionalInterface
interface Calculate{
	int operation(int x, int y);
}

public class Topic3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Calculate add = (x,y) -> x + y;
		Calculate multi = (x,y) -> x * y;
		Calculate sub = (x,y) -> x - y;
		Calculate div = (x,y) -> x / y;
		
		System.out.println(add.operation(10, 20));
		System.out.println(multi.operation(10, 2));
		System.out.println(sub.operation(30, 20));
		System.out.println(div.operation(100, 20));

	}

}
