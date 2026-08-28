package Threads;

public class MyThread extends Thread {
	
	public void run() {
		System.out.println("thread is running");
	}

	public static void main(String[] args) {
		MyThread mt=new MyThread();
		Thread t1=new Thread(mt);
		System.out.println(t1.getState());
		t1.start();
		System.out.println("runnable state");
		try {
			t1.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("program completed");
		
		
	}

}
