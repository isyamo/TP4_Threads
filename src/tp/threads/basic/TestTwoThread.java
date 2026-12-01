package tp.threads.basic;

public class TestTwoThread {

	public static void main(String[] args) {
        new Thread(new TwoTask("*****"), "T1").start();
        new Thread(new TwoTask("-----"), "T2").start();
    }

}
