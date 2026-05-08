import java.util.ArrayList;
import java.util.List;

public class Route {
    private List<City> path;

    // Normal Constructor
    public Route() {
        this.path = new ArrayList<>();
    }

    // COPY CONSTRUCTOR (Derin Kopyalama İçin)
    public Route(Route other) {
        // City nesneleri immutable olduğu için listeyi yeni bir ArrayList içine almak yeterli
        this.path = new ArrayList<>(other.path);
    }

    public List<City> getPath() { return path; }
    public void addCity(City city) { this.path.add(city); }

    // Rota maliyetini hesaplayan metot (Depot -> C1 -> C2 -> ... -> Depot)
    public int calculateCost(City depotCity) {
        if (path.isEmpty()) return 0;

        int cost = 0;
        // 1. Depottan ilk şehre gidiş
        cost += TurkishNetwork.distance[depotCity.getId()][path.get(0).getId()];

        // 2. Şehirler arası dolaşım
        for (int i = 0; i < path.size() - 1; i++) {
            cost += TurkishNetwork.distance[path.get(i).getId()][path.get(i + 1).getId()];
        }

        // 3. Son şehirden depota dönüş
        cost += TurkishNetwork.distance[path.get(path.size() - 1).getId()][depotCity.getId()];

        return cost;
    }
}