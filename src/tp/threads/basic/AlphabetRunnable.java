package tp.threads.basic;

public class AlphabetRunnable implements Runnable {

	@Override
	public void run() {
		for (char a = 'A'; a <= 'Z'; a++) {

			System.out.print(a);

			try {
				Thread.sleep(10); // pause de 10 ms

			} catch (InterruptedException e) {
				
				// Gestion simple de l'interruption
				
				Thread.currentThread().interrupt();
			}

		}
		System.out.print("\n");
		
	}
}