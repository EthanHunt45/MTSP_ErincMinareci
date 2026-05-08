import com.lexicalscope.jewel.cli.CliFactory;
import com.lexicalscope.jewel.cli.ArgumentValidationException;

public class Main {
    public static void main(String[] args) {
        try {
            TSPArgs parsedArgs = CliFactory.parseArguments(TSPArgs.class, args);

            int numDepots = parsedArgs.getDepots();
            int numSalesmen = parsedArgs.getSalesmen();

            boolean isVerbose = parsedArgs.isVerbose();

            // --- PART I: 100,000 Rastgele Çözüm Üretimi ---
            Solution bestRandomSolution = null;
            int bestCost = Integer.MAX_VALUE;

            System.out.println("100.000 rastgele çözüm üretiliyor, lütfen bekleyin...");

            for (int i = 0; i < 100000; i++) {
                Solution currentSolution = RandomSolutionGenerator.generate(numDepots, numSalesmen);
                int currentCost = currentSolution.calculateTotalCost();

                // Eğer daha iyi bir çözüm (daha düşük maliyet) bulduysak, onu en iyi olarak kaydet
                if (currentCost < bestCost) {
                    bestCost = currentCost;
                    bestRandomSolution = currentSolution;
                }
            }

            // Part-I Sonucu En İyi Rastgele Çözümü Yazdır
            System.out.println("\n--- PART I: EN İYİ RASTGELE ÇÖZÜM ---");
            SolutionPrinter.print(bestRandomSolution, isVerbose);

            // --- PART II: Heuristic Optimizasyon ---
            Solution optimizedSolution = HeuristicAlgorithm.run(bestRandomSolution, 5000000);
            System.out.println("\n--- PART II: HEURISTIC SONRASI EN İYİ ÇÖZÜM ---");
            SolutionPrinter.print(optimizedSolution, isVerbose);

            // --- PART III: JSON Çıktısı Alma ---
            // 1. Ödevin ana dizinde istediği sabit isimli dosya
            JsonExporter.export(optimizedSolution, "solution.json");

            // 2. Sunucu testi için parametreli isimli dosya (Örn: solution_d4s2.json)
            String paramFilename = "solution_d" + numDepots + "s" + numSalesmen + ".json";
            JsonExporter.export(optimizedSolution, paramFilename);

        } catch (ArgumentValidationException e) {
            System.err.println("Argüman hatası! Örnek kullanım: java -jar target/mTSP.jar -d 5 -s 2 -v");
        }
    }
}