package ex4;

class Test {
    public static void main(String args[]) {
        final Customer c = new Customer();

        Thread t1 = new Thread() {
            public void run() {
                c.withdraw(15000);
            }
        };

        Thread t2 = new Thread() {
            public void run() {
                c.deposit(10000);
            }
        };

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (Exception e) {
        }

        System.out.println("Solde final : " + c.amount);
    }
}