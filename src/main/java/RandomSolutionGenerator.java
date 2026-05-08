import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class RandomSolutionGenerator {

    public static Solution generate(int numDepots, int numSalesmen) {
        // 1. Tüm şehirleri (81 il) bir listeye doldur ve sırasını tamamen karıştır
        List<City> allCities = new ArrayList<>();
        for (int i = 0; i < TurkishNetwork.cities.length; i++) {
            allCities.add(new City(i, TurkishNetwork.cities[i]));
        }
        Collections.shuffle(allCities); // Rastgelelik buradan geliyor

        Solution solution = new Solution();
        List<Route> allRoutes = new ArrayList<>();

        // 2. Karıştırılmış listenin ilk 'numDepots' kadarını Depot (Merkez) olarak ata
        for (int i = 0; i < numDepots; i++) {
            City hub = allCities.get(i);
            Depot depot = new Depot(hub, numSalesmen);
            solution.addDepot(depot);

            // Tüm rotaları tek bir düz listede toplayalım ki şehirleri kolay dağıtalım
            allRoutes.addAll(depot.getRoutes());
        }

        // 3. Kural: "Her rotada en az 1 şehir olmalı" 
        // Kalan şehirlerin ilk kısmını, her rotaya tam 1'er adet düşecek şekilde paylaştır
        int currentCityIndex = numDepots;
        for (Route route : allRoutes) {
            route.addCity(allCities.get(currentCityIndex));
            currentCityIndex++;
        }

        // 4. Geriye kalan tüm şehirleri tamamen rastgele rotalara dağıt
        Random random = new Random();
        while (currentCityIndex < allCities.size()) {
            // Rastgele bir rota seç
            Route randomRoute = allRoutes.get(random.nextInt(allRoutes.size()));
            randomRoute.addCity(allCities.get(currentCityIndex));
            currentCityIndex++;
        }

        return solution;
    }
}