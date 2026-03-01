import java.util.concurrent.Semaphore;

public class Banheiro {

    public static final Semaphore semaforo = new Semaphore(3, true);

    public void usar () {
        // simula uso do banheiro
    }
}