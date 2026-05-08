import java.util.ArrayList;
import java.util.List;

public class SolutionPrinter {

    public static void print(Solution solution, boolean isVerbose) {
        int depotCounter = 1;
        for (Depot depot : solution.getDepots()) {
            // Depot başlığını yazdır
            System.out.print("Depot" + depotCounter + ": ");
            System.out.println(isVerbose ? depot.getHub().getName() : depot.getHub().getId());

            int routeCounter = 1;
            for (Route route : depot.getRoutes()) {
                System.out.print("Route" + routeCounter + ": ");
                List<String> cityRepresentations = new ArrayList<>();

                // Rotadaki şehirleri topla
                for (City city : route.getPath()) {
                    cityRepresentations.add(isVerbose ? city.getName() : String.valueOf(city.getId()));
                }

                // Verbose ise virgül+boşluk, değilse sadece virgül ile birleştir
                System.out.println(String.join(isVerbose ? ", " : ",", cityRepresentations));
                routeCounter++;
            }
            depotCounter++;
        }
        System.out.println("**Total cost is " + solution.calculateTotalCost());
    }
}