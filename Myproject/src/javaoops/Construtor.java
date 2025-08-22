package javaoops;

class Student{
	int s_id;
	String s_name;
	
	Student(){//default constructor
		s_id = 10;
		s_name = "John";
		
		System.out.println("Default constructor gets executed.....");
		
	}
	void getInfo() {
		System.out.println(s_id + " " + s_name);
	}
}

public class Construtor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Student sObj = new Student();
		sObj.getInfo();

	}

}
