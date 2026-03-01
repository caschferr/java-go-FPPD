import java.util.ArrayList;

public class App extends Thread {

    public static void main(String[] args) {
        long start = System.currentTimeMillis();
        ArrayList<Thread> threadsArray = new ArrayList<Thread>();
        for (int i = 0; i < 10; i++) {
            threadsArray.add(new Thread(new Pessoa ("Pessoa ".concat(Integer.toString(i + 1)))));
        }

        for (Thread t : threadsArray) {
            t.start();
        }

        for (Thread t : threadsArray) {
            try {
                t.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        long finish = System.currentTimeMillis();

        System.out.println("Tempo decorrido: " + (finish - start) / 1000 + "s");
    }
}
