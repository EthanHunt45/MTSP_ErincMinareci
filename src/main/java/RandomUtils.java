import java.util.Random;

public class RandomUtils {
    private static final Random random = new Random();

    // Verilen aralıkta [0, max) birbirinden farklı iki rastgele sayı üretir
    public static int[] getTwoDistinctRandomNumbers(int max) {
        if (max < 2) return null; // Eğer aralıkta 2'den az eleman varsa farklı sayı seçilemez

        int first = random.nextInt(max);
        int second;
        do {
            second = random.nextInt(max);
        } while (first == second);

        return new int[]{first, second};
    }

    // Sadece rastgele sayı almak için sarmalayıcı (wrapper)
    public static int getRandomInt(int max) {
        return random.nextInt(max);
    }
}