import java.util.List;
import java.util.ArrayList;
import java.util.concurrent.Semaphore;

public class JavaApplication {
    public static void main(String[] args) throws Exception {
        /*
         * List<String> produits = new ArrayList<>();
         * // on remplit la liste
         * Semaphore s = new Semaphore(1);
         * for (int i = 0; i < 1000; i++) {
         * produits.add("numéro " + i);
         * }
         * Consommateur cons = new Consommateur(produits, s);
         * Consommateur cons2 = new Consommateur(produits, s);
         * cons2.start();
         * cons.start();
         */
        Semaphore s = new Semaphore(0);
        for (int i = 0; i < 10; i++) {
            RDV rdv = new RDV(10, s);
            rdv.start();
        }
    }
}