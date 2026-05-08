import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class JsonExporter {

    // JSON'un tam istenen formatta çıkması için iç içe (nested) sınıflar kullanıyoruz
    private static class SolutionJsonFormat {
        List<DepotJsonFormat> solution = new ArrayList<>();
    }

    private static class DepotJsonFormat {
        String depot;
        List<String> routes = new ArrayList<>();
    }

    public static void export(Solution solution, String filename) {
        // Ana çıktı objemizi oluşturuyoruz
        SolutionJsonFormat outputFormat = new SolutionJsonFormat();

        // Çözümümüzdeki nesneleri JSON formatına uygun string'lere çeviriyoruz
        for (Depot depot : solution.getDepots()) {
            DepotJsonFormat dFormat = new DepotJsonFormat();
            dFormat.depot = String.valueOf(depot.getHub().getId());

            for (Route route : depot.getRoutes()) {
                StringBuilder routeBuilder = new StringBuilder();
                List<City> path = route.getPath();

                for (int i = 0; i < path.size(); i++) {
                    routeBuilder.append(path.get(i).getId());
                    if (i < path.size() - 1) {
                        routeBuilder.append(" "); // Şehir ID'leri arasında sadece boşluk olmalı
                    }
                }
                dFormat.routes.add(routeBuilder.toString());
            }
            outputFormat.solution.add(dFormat);
        }

        // Gson ile dosyaya yazdırma işlemi (setPrettyPrinting ile okunaklı yapıyoruz)
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        try (FileWriter writer = new FileWriter(filename)) {
            gson.toJson(outputFormat, writer);
            System.out.println("Başarılı: Çözüm '" + filename + "' dosyasına kaydedildi.");
        } catch (IOException e) {
            System.err.println("JSON dosyası kaydedilirken bir hata oluştu: " + e.getMessage());
        }
    }
}