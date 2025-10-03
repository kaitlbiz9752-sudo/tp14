package ma.projet.lambda;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class ComparateurCompose {
    public static void main(String[] args) {
        
        List<Individu> individus = Arrays.asList(
            new Individu("Jean", "Dupont", 30),
            new Individu("Marie", "Martin", 25),
            new Individu("Pierre", "Dupont", 40),
            new Individu("Sophie", "Martin", 35),
            new Individu("Paul", "Dupont", 20)
        );

        
        Comparator<Individu> comparateur = Comparator
            .comparing(Individu::getNom)
            .thenComparing(Individu::getPrenom)
            .thenComparingInt(Individu::getAge);

        System.out.println("Liste triée (nom → prénom → âge) :");
        individus.stream()
            .sorted(comparateur)
            .forEach(System.out::println);

       
        Comparator<Individu> comparateurVariante = Comparator
            .comparing(Individu::getNom)
            .thenComparing(Individu::getAge, Comparator.reverseOrder());

        System.out.println("\nListe triée (variante: nom → âge décroissant) :");
        individus.stream()
            .sorted(comparateurVariante)
            .forEach(System.out::println);
    }
}
