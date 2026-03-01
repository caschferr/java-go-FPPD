public class MinhaSegundaThread extends Thread {
    private final int threadId;

    // private static final Object lock = new Object();

    public MinhaSegundaThread (int threadId) {
        this.threadId = threadId;
    }

    @Override
    public void run() {
        for (int i = 10; i >= 1; i--){
            //synchronized (lock) {
                System.out.printf("(2) threadId %d: %d\n", threadId, i);
            //}
            try {
                sleep(1000);
            }
            catch (Exception e) {
                System.out.println("Algo deu errado: ");
                e.printStackTrace();
                System.exit(1);
            }
        }

        System.out.printf("(2) Thread %d finalizada\n", threadId);
    }
}
