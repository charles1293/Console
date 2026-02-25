import java.util.concurrent.Semaphore;

public class Lecteur extends Thread {
    Semaphore s;
    static int compteur = 0;

    public Lecteur(Semaphore s) {
        this.s = s;
    }

    @Override
    public void run() {
        while (true) {
            System.out.println(getName() + "Lecteur " + getName() + " entre en lecture");
            // section de lecture
            // ok plusieurs lecteurs, mais pas de rédacteurs
            System.out.println(getName() + "Lecteur " + getName() + " sort de lecture");
        }
    }
}
