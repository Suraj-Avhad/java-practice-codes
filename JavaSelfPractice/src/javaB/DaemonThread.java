package javaB;

public class DaemonThread extends Thread {
	
	public void run() {
		System.out.println("Daemon thread");
	}

	public static void main(String[] args) {
		System.out.println("main thread");
		
		DaemonThread D = new DaemonThread();
		D.setDaemon(true);
		D.start();

	}

}
