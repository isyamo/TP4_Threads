package tp.threads.compte;



public class Operation extends Thread {

	private final Compte compte;

	public Operation(String nom, Compte c) {
		super(nom);
		compte = c;
	}

	private void operationNulle() {
		int i = (int) (Math.random() * 10000);
		compte.ajouter(i);
		try {
			Thread.sleep(1); // Tester 1 ou 10 ms pour favoriser l'interleaving
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			return;
		}
		compte.retirer(i);
	}

	@Override
	public void run() {
		while (!isInterrupted()) {
			operationNulle();
			int s = compte.getSolde();
			if (s != 0) {
				System.out.println(getName() + ": solde incohérent = " + s);
			}
		}
	}

	public static void main(String[] args) {
		Compte c = new Compte();
		for (int i = 0; i < 20; i++) {
			new Operation("" + (char) ('A' + i), c).start();
		}
	}

}
