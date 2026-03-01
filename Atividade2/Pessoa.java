import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Pessoa implements Runnable {

    Random r = new Random();

    String nome;
    int counter;

    @Override
    public void run() {
        try {
            System.out.println(this.nome + " está esperando um banheiro ser liberado.");

            // Desafio 2 - tryAcquire
            if(!Banheiro.semaforo.tryAcquire(5, TimeUnit.SECONDS))
                System.out.println(this.nome + " desistiu.");

            // Desafio 1 - tempo de uso aleatório entre 1 e 5 segundos
            int i = r.nextInt(5);
            i++;

            System.out.printf("%s está usando um banheiro. (%ds)\n", this.nome, i);
            Thread.sleep(i*1000);

        } catch (InterruptedException e) {
            e.printStackTrace();

        } finally {
            System.out.println(this.nome + " liberou um banheiro.");
            Banheiro.semaforo.release();

        }
    }

    public Pessoa (String nome) {
        this.nome = nome;
        this.counter = 0;
    } 

}
