package tp.threads.gare;

public class Gare {
	private boolean trainPresent = false;
	private int capacite = 0;

	// Méthode appelée par les passagers pour attendre et embarquer
	public synchronized void attendreTrain(String nomPassager) throws InterruptedException {
		System.out.println(nomPassager + " : j'attends le train.");

		// On utilise while pour revérifier la condition après chaque réveil
		while (!trainPresent || capacite <= 0) {
			wait();
		}

		capacite--;
		System.out.println(nomPassager + " : j'embarque (places restantes = " + capacite + ").");
	}

	// Méthode appelée par le train à son arrivée
	public synchronized void arriveeTrain(int places) {
		trainPresent = true;
		capacite = places;
		System.out.println("Le train arrive avec " + places + " places.");
		notifyAll(); // Réveille tous les passagers en attente
	}

	// Méthode appelée par le train à son départ
	public synchronized void departTrain() {
		trainPresent = false;
		System.out.println("Le train est reparti.");
	}
}