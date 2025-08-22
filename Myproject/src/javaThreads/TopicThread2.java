package javaThreads;

public class TopicThread2 implements Runnable {
	//Using Runnable Interface
	public void run() {
		System.out.println("Thread is Running.....");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TopicThread2 obj = new TopicThread2();
		Thread t1 = new Thread(obj);
		t1.start();
	}
}
