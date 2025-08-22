package javaoops.interfce;



//interface will have only abstract methods
//by default method inside interface is abstract and public

interface I1{
	void personalLoan();
	void educationLoan();
}

//inheritance happens through implement keyword for interface
class SBI implements I1{
	public void personalLoan() {
		System.out.println("Rate of interest : 11%");
		
	}
	public void educationLoan() {
		System.out.println("Rate of interest : 7%");
		
	}
	
}

public class Topic2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// TODO Auto-generated method stub
				SBI obj = new SBI();
				obj.educationLoan();
				obj.personalLoan();

	}

}
