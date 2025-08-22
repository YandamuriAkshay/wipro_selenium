package javaoops;

class Person{
	int id = 10;
	String name = "Alex";
	
	void getInfo() {
		System.out.println(id + " " + name);
	}
}
public class Topicclassandobject {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Person obj = new Person();
		obj.getInfo();

	}

}
