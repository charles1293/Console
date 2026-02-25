import java.util.concurrent.Semaphore;

public class Redacteur extends Thread {
    Semaphore s;

    public Redacteur(Semaphore s) {
        this.s = s;
    }

    @Override
    public void run() {
        while (true) {
            try {
                s.acquire();
            } 
            catch (InterruptedException ex) {
            }
            System.out.println(getName() + "Rédacteur " + getName() + " entre en écriture");
            // section d'écriture
            // un seul rédacteur et aucun lecteur
            s.release();
            System.out.println(getName() + "Rédacteur " + getName() + " sort de écriture");

            try {
                sleep(1000);
            } catch (InterruptedException ex) {
            }
           


        }
    }
}