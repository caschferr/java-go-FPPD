public class AppBanco extends Thread {
    private final int threadId;
    private static final ContaBancaria conta = new ContaBancaria(1000);

    public AppBanco(int threadId) {
        this.threadId = threadId;
    }

    @Override
    public void run() {
        if (this.threadId % 2 == 0) {
            for (int i = 0; i < 100; i++) {
                    conta.depositar(200);
                System.out.println("Depositou R$ 200");
            }
        } else {
            for (int i = 0; i < 100; i++) {
                conta.sacar(200);
                System.out.println("Sacou R$ 200");
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        AppBanco[] threads = new AppBanco[2];
        for (int i = 0; i < 2; i++) {
            threads[i] = new AppBanco(i);
            threads[i].start();
        }

        for (AppBanco t: threads) {
            t.join();
        }

        System.out.printf("Valor final: R$ %d\n", conta.getSaldo());
    }
}
