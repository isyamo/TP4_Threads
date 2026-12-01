package tp.threads.basic;

public class TestAlphabetRunnable {

	public static void main(String[] args) throws InterruptedException {
		AlphabetRunnable A1 = new AlphabetRunnable();
		AlphabetRunnable A2 = new AlphabetRunnable();

		Thread T1 = new Thread(A1, "INFO_S5");
		
		Thread T2 = new Thread(A2, "INFO_S3");

		T1.start();
        T2.start();
		
		T1.join();
		T2.join();
		
		String a = "MK" ;
		System.out.print(Thread.currentThread().getName() + ":" + a + " ");
	}

}
