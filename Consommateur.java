import java.util.List;
import java.util.concurrent.Semaphore;

public class Consommateur extends Thread {
    List<String> produits;
    Semaphore s;

    public Consommateur(List<String> produits, Semaphore s) {
        this.produits = produits;
        this.s = s;
    }

    @Override
    public void run() {
        while (true) {
            try {
                s.acquire();
            } catch (InterruptedException ex) {
            }
            if (produits.isEmpty()){
                s.release();
                break;
            }

            int last = produits.size() - 1;
            System.out.println(getName() + " tente de lire le produit :" + last);
            String produit = produits.get(last);
            System.out.println(getName() + " a lu le produit : " + produit);
            System.out.println(getName() + " tente d'enlever le produit : " + produit);
            produits.remove(last);
            System.out.println(getName() + " a enlevé le produit : " + produit);
            s.release();
        }
        System.out.println(getName() + " a fini");
    }
}