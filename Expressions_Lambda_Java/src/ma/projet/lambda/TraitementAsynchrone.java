package ma.projet.lambda;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class TraitementAsynchrone {
    public static void main(String[] args) throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(4);

       
        CompletableFuture<String> telecharger = CompletableFuture.supplyAsync(() -> {
            System.out.println("Téléchargement... (Thread: " + Thread.currentThread().getName() + ")");
            try {
                TimeUnit.SECONDS.sleep(2); // 
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return "Données téléchargées";
        }, executor);

      
        CompletableFuture<String> traiter = telecharger.thenApplyAsync(donnees -> {
            System.out.println("Traitement... (Thread: " + Thread.currentThread().getName() + ")");
            try {
                TimeUnit.SECONDS.sleep(1); 
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return donnees.toUpperCase();
        }, executor);

      
        traiter.thenAccept(resultat -> {
            System.out.println("Résultat final: " + resultat);
        });

       
        traiter.join();

       
        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS);
    }
}
