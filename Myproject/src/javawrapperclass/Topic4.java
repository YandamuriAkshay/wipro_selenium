package javawrapperclass;

public class Topic4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		byte b = 2;
		Byte bObj = Byte.valueOf(b);
		
		int i = 40;
		Integer intObj = Integer.valueOf(i);
		
		float f = 16.6f;
		Float floatObj = Float.valueOf(f);
		
		double d = 250.557775;
		Double doubleObj = Double.valueOf(d);
		
		char c = 'a';
		Character charObj = c;
		
		System.out.println("Printing as Objects");
		System.out.println(bObj);
		System.out.println(intObj);
		System.out.println(floatObj);
		System.out.println(doubleObj);
		System.out.println(charObj);
		
		byte bv = bObj;
		int iv = intObj;
		float fv = floatObj;
		double dv = doubleObj;
		char cv = charObj;
		
		System.out.println("----------------------");
		System.out.println("Printing as Data types");
		System.out.println(bv);
		System.out.println(iv);
		System.out.println(fv);
		System.out.println(dv);
		System.out.println(cv);
	}

}
