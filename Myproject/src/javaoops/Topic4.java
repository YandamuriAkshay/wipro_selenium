package javaoops;

class Employee1{
	int emp_id;
	String emp_name;
	static String emp_company = "Wipro";
	
    Employee1 (int emp_id, String emp_name){
		this.emp_id = emp_id;
		this.emp_name = emp_name;
	}
	
	void getEmpInfo() {
		System.out.println(this.emp_id + " " + this.emp_name + " " + emp_company);
	}
}

public class Topic4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee1 empoObj1 = new Employee1(101, "Alex");
		Employee1 empoObj2 = new Employee1(101, "Alex");
		Employee1 empoObj3 = new Employee1(101, "Alex");
		Employee1 empoObj4 = new Employee1(101, "Alex");
		
		empoObj1.getEmpInfo();
		empoObj2.getEmpInfo();
		empoObj3.getEmpInfo();
		empoObj4.getEmpInfo();
		

	}

}
