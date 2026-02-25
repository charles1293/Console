import java.util.concurrent.Semaphore;

public class RDV extends Thread {
    int n;
    Semaphore s;
    static int compteur = 0;

    public RDV(int n, Semaphore s) {
        this.n = n;
        this.s = s;
    }

    @Override
    public void run() {

        System.out.println(getName() + "débute sa première partie");

        compteur++;
        if (compteur < n) {

            try {
                s.acquire();
            } 
            catch (InterruptedException ex) {
            }
            
        }
    
        compteur--;
        if (compteur != 0) s.release();
        System.out.println(getName() + "débute sa seconde partie");
    }
}
