package java_conditions;

public class Topic2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int percentage = 65;
		if (percentage >=85 && percentage <= 100) {
			System.out.println("FCD");
		}
		else if(percentage >= 60 && percentage <= 85) {
			System.out.println("First Class");
		}
		else if(percentage >= 30 && percentage <= 60) {
			System.out.println("pass Class");
		}
		else if(percentage >= 0 && percentage <= 35) {
			System.out.println("Fail");
		}
		else {
			System.out.println("Enter numbers btw 10 to 100");
		}

	}

}
