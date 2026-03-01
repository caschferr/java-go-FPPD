class MinhaPrimeiraThread extends Thread {

    private final int threadId;
    // private static final Object lock = new Object();

    public MinhaPrimeiraThread (int threadId){
        this.threadId = threadId;
    }
    
    @Override
    public void run() {
        for (int i = 1; i <= 10; i++){
            //synchronized (lock) {
                System.out.printf("(1) threadId %d: %d\n", threadId, i);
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

        System.out.printf("(1) Thread %d finalizada\n", threadId);
    }

    public static void main(String[] args) throws InterruptedException {
        final int NUM_THREADS = 10;
        Thread[] threads = new Thread[NUM_THREADS];
        
        for (int i = 0; i < NUM_THREADS; i+=2) {
            threads[i] = new MinhaPrimeiraThread(i);
            threads[i].start();

            threads[i+1] = new MinhaSegundaThread(i + 1);
            threads[i+1].start();
        }

        for (int i = 0; i < NUM_THREADS; i++) {
            threads[i].join();
        }
    }
}