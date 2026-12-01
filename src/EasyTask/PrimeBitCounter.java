package EasyTask;

import java.util.stream.IntStream;

public class PrimeBitCounter {

    private boolean isPrime(int n) {
        return n >= 2 && IntStream.rangeClosed(2, (int) Math.sqrt(n))
                .noneMatch(i -> n % i == 0);
    }

    public int[] countPrimeBits(int n){
        int primeNumber = IntStream.rangeClosed(2, n)
                .filter(this::isPrime)
                .reduce(0, (best, current) ->
                        Integer.bitCount(current) >= Integer.bitCount(best) ? current : best
                );
        return new int[]{Integer.bitCount(primeNumber), primeNumber};
    }

}
