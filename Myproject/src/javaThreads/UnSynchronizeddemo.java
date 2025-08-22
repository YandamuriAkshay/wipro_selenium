package javaThreads;

class PrintDemo1 {
	public void printCount() {
		try {
			for(int i = 5; i > 0; i--) {
				System.out.println("Counter: " + i);
			}
		}catch(Exception ex) {
			System.out.println("Thread Interrupted....");
		}
	}
	
}

class Task6 extends Thread{
	private Thread t;
	private String threadName;
	PrintDemo PD;
	
	Task6(String threadName, PrintDemo PD){
		this.threadName = threadName;
		this.PD = PD;
	}
	
	public void run() {
		
		synchronized (PD) {
			PD.printCount();
			System.out.println("Thread " + threadName + " entering synchronized block");
			}
		System.out.println("Thread " + threadName + " exiting");
	}
	
	public void start() {
		System.out.println("Starting " + threadName);
		if(t == null) {
			t = new Thread(this, threadName);
			t.start();
		}
	}
}

public class UnSynchronizeddemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
        PrintDemo PD = new PrintDemo ();
		
		Task6 t1 = new Task6 ("Thread = 1", PD);
		Task6 t2 = new Task6("Thread = 2", PD);
		
		t1.start();
		t2.start();
		
		try {
			t1.join();
			t2.join();
		}catch(Exception ex) {
			System.out.println("Interrupted...");
		}
	}

}
