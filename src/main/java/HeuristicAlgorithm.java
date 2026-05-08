import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class HeuristicAlgorithm {

    public static Solution run(Solution initialSolution, int iterations) {
        Solution bestSolution = initialSolution;
        int bestCost = bestSolution.calculateTotalCost();

        Move[] moves = new Move[]{
                new SwapNodesInRoute(),
                new SwapHubWithNodeInRoute(),
                new SwapNodesBetweenRoutes(),
                new InsertNodeInRoute(),
                new InsertNodeBetweenRoutes()
        };

        // Hangi hamlenin kaç kez kazanç sağladığını saymak için
        Map<String, Integer> moveGains = new HashMap<>();
        for (Move move : moves) {
            moveGains.put(move.getName(), 0);
        }

        Random random = new Random();

        System.out.println("Heuristic algoritma başlatıldı (" + iterations + " iterasyon)...");

        for (int i = 0; i < iterations; i++) {
            // 1. Rastgele bir hamle seç 
            Move selectedMove = moves[random.nextInt(moves.length)];

            // 2. DEEP COPY: Mevcut en iyi çözümün bir kopyasını al 
            Solution candidateSolution = new Solution(bestSolution);

            // 3. Hamleyi uygula 
            boolean isValidMove = selectedMove.apply(candidateSolution);

            if (isValidMove) {
                int newCost = candidateSolution.calculateTotalCost();

                // 4. Eğer daha iyi (düşük) maliyetse kabul et 
                if (newCost < bestCost) {
                    bestCost = newCost;
                    bestSolution = candidateSolution; // Yedek artık ana çözüm oldu

                    // Başarıyı kaydet
                    moveGains.put(selectedMove.getName(), moveGains.get(selectedMove.getName()) + 1);
                }
                // Eğer kötü sonuçlandıysa hiçbir şey yapmıyoruz. 
                // candidateSolution (kopya) silinip gidiyor. Eski bestSolution korunuyor (Rollback mantığı). 
            }
        }

        // Kazanç sağlayan hamleleri JSON formatına benzer şekilde ekrana basıyoruz
        System.out.println("{\n" +
                "  \"swapHubWithNodeInRoute\": " + moveGains.get("swapHubWithNodeInRoute") + ",\n" +
                "  \"insertNodeBetweenRoutes\": " + moveGains.get("insertNodeBetweenRoutes") + ",\n" +
                "  \"swapNodesInRoute\": " + moveGains.get("swapNodesInRoute") + ",\n" +
                "  \"swapNodesBetweenRoutes\": " + moveGains.get("swapNodesBetweenRoutes") + ",\n" +
                "  \"insertNodeInRoute\": " + moveGains.get("insertNodeInRoute") + "\n" +
                "}");

        return bestSolution;
    }
}