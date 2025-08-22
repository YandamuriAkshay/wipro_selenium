package javaoops.interfce;

interface Microphone{
	void volume();
}

public class Topic4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Microphone obj = new Microphone() { 
		    @Override
		    public void volume() {
		    	System.out.println("Volume is High");
		    }
	    };
	    obj.volume();
	}
}
