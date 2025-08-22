package javaoops;

class Employee{
	int e_id;
	String e_name;
	
	Employee(){
		System.out.println("Default Constructor");
	}
	//
	Employee(int e_id, String e_name){
		this.e_id = e_id;
		this.e_name = e_name;
	}
	
	void getInfo() {
		System.out.println(this.e_id + " " + this.e_name);
	}
}
public class Parameterizedconstr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee eObj1 = new Employee(101, "Akshay");
		eObj1.getInfo();
		
		Employee eObj2 = new Employee(102, "Ganesh");
		eObj2.getInfo();
		

	}

}
