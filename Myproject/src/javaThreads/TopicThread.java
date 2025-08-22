package javaThreads;


public class TopicThread extends Thread{
	public void run() {
		System.out.println("Thread is running");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TopicThread obj = new TopicThread();
		obj.start();
	}

}
