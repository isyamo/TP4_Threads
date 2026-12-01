package tp.threads.gare;

public class TestGare {
	public static void main(String[] args) {
		Gare gare = new Gare();

		// Création et lancement de 5 passagers
		for (int i = 1; i <= 5; i++) {
			Thread t = new Thread(new Passager("Passager-" + i, gare));
			t.start();
		}

		// Création et lancement d'un train (3 places, arrive en 3s, reste 2s)
		Train train = new Train(gare, 3, 3000, 2000);
		train.start();
	}
}