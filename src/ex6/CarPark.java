package ex6;

import java.util.Random;

public class CarPark {

	private int capacity;
	private int carsInside = 0; // Compteur pour vérifier l'occupation réelle

	public CarPark(int capacity) {
		this.capacity = capacity; // Nombre de places libres au départ
	}

	public synchronized void arrive() {
		System.out.println(Thread.currentThread().getName() + " arrive");

		// Tant qu'il n'y a plus de place libre, la voiture attend
		while (capacity == 0) {
			System.out.println(Thread.currentThread().getName() + " attend...");
			try {
				wait();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				return;
			}
		}

		// Une place est disponible ==> la voiture entre
		capacity--;
		carsInside++;
		System.out.println(Thread.currentThread().getName() + " entre dans le parking [il reste " + capacity
				+ " place(s), voitures dedans : " + carsInside + "]");
	}

	public synchronized void depart() {
		System.out.println(Thread.currentThread().getName() + " repart");
		capacity++;
		carsInside--;
		System.out.println(
				"Une place s'est libérée [il reste " + capacity + " place(s), voitures dedans : " + carsInside + "]");
		notifyAll(); // Réveille les voitures en attente
	}

	public static void main(String args[]) {
		CarPark carpark = new CarPark(4); // Parking de 4 places
		Random r = new Random();

		for (int i = 0; i < 100; i++) {
			try {
				// Délai entre 0 et 4 secondes entre l'arrivée de deux voitures
				Thread.sleep(r.nextInt(5) * 1000);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
			new Thread(new Cars("voiture" + i, carpark)).start();
		}
	}
}