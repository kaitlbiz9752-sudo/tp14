package ma.projet.lambda;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class LambdaIntro {

    public static void main(String[] args) {
        System.out.println("Bienvenue dans le TP sur les expressions lambda!");

        
        Runnable r = () -> System.out.println("Exécution d'une lambda Runnable");
        r.run();

        
        List<Integer> nombres = new ArrayList<>();
        nombres.add(10);
        nombres.add(20);
        nombres.add(30);
        nombres.add(40);

       
        System.out.println("Affichage des nombres avec forEach:");
        nombres.forEach(n -> System.out.println(n));

        
        Predicate<Integer> sup20 = n -> n > 20;
        System.out.println("Nombres supérieurs à 20:");
        for (Integer n : nombres) {
            if (sup20.test(n)) {
                System.out.println(n);
            }
        }

       
        Consumer<Integer> doubler = n -> System.out.println(n * 2);
        System.out.println("Nombres doublés:");
        nombres.forEach(doubler);

        
        Calcul calcul = (a, b) -> a + b;
        int resultat = calcul.operation(5, 3);
        System.out.println("Résultat de l'addition via lambda: " + resultat);
    }

    
    @FunctionalInterface
    interface Calcul {
        int operation(int a, int b);
    }
}
