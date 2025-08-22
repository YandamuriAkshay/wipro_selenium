package java_conditions;

public class Topic3a {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String day = "FIVE";
		switch(day) {
		case "ONE":
			System.out.println("Monday");
			break;
			
		case "TWO":
			System.out.println("Tuesday");
			break;
			
		case "THREE":
			System.out.println("wednesday");
			break;
			
		case "FOUR":
			System.out.println("Thursday");
			break;
			
		case "FIVE":
			System.out.println("Firday");
			break;
			
		case "SIX":
			System.out.println("Saturday");
			break;
			
		case "SEVEN":
			System.out.println("Sunday");
			break;
			
		default:
			System.out.println("Enter weekdays btw 1 to 7");
			break;
		}

	}

}
