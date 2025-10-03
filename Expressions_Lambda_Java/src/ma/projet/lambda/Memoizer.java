package ma.projet.lambda;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

public class Memoizer {

    public static void main(String[] args) {
        // Version non-memoized de Fibonacci (classique récursive)
        System.out.println("Version non-memoized:");
        long start = System.currentTimeMillis();
        System.out.println("fibonacci(10) = " + fibonacciNonMemoized(10));
        System.out.println("Temps: " + (System.currentTimeMillis() - start) + "ms");

        // Version memoized de Fibonacci
        Function<Integer, Long>[] fibonacciMemoizedHolder = new Function[1];
        fibonacciMemoizedHolder[0] = memoize(n -> {
            if (n <= 1) return (long) n;
            return fibonacciMemoizedHolder[0].apply(n - 1) + fibonacciMemoizedHolder[0].apply(n - 2);
        });
        Function<Integer, Long> fibonacciMemoized = fibonacciMemoizedHolder[0];

        System.out.println("\nVersion memoized:");
        start = System.currentTimeMillis();
        System.out.println("fibonacci(10) = " + fibonacciMemoized.apply(10));
        System.out.println("Temps: " + (System.currentTimeMillis() - start) + "ms");

        // Deuxième appel (instantané grâce au cache)
        System.out.println("\nDeuxième appel memoized:");
        start = System.currentTimeMillis();
        System.out.println("fibonacci(10) = " + fibonacciMemoized.apply(10));
        System.out.println("Temps: " + (System.currentTimeMillis() - start) + "ms");
    }

    // Fonction classique récursive non-memoized
    private static long fibonacciNonMemoized(int n) {
        if (n <= 1) return n;
        return fibonacciNonMemoized(n - 1) + fibonacciNonMemoized(n - 2);
    }

    /**
     * Implémentation générique d'un memoizer.
     * @param function La fonction à mettre en cache
     * @param <T> Type de l'argument
     * @param <R> Type du résultat
     * @return Une fonction memoized
     */
    public static <T, R> Function<T, R> memoize(Function<T, R> function) {
        Map<T, R> cache = new ConcurrentHashMap<>();
        return input -> cache.computeIfAbsent(input, function);
    }
}