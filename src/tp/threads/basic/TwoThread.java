package tp.threads.basic;

import java.util.Iterator;

public class TwoThread extends Thread {

	private String message;

	public TwoThread(String message) {
		this.message = message;
	}

	@Override
	public void run() {
		for (int i = 1; i <= 5; i++) {
			System.out.println(getName() + " : " + message + " (" + i + ")");
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				interrupt();
			}
		}
	}
}
