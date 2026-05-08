import java.util.ArrayList;
import java.util.List;

public class Depot {
    private City hub;
    private List<Route> routes;

    // Normal Constructor
    public Depot(City hub, int numSalesmen) {
        this.hub = hub;
        this.routes = new ArrayList<>();
        // Satıcı sayısı kadar boş rota
        for (int i = 0; i < numSalesmen; i++) {
            routes.add(new Route());
        }
    }

    // COPY CONSTRUCTOR (Deep Copy)
    public Depot(Depot other) {
        this.hub = other.hub; // City immutable
        this.routes = new ArrayList<>();
        // İçindeki her rotayı KOPYA KURUCU ile klonlayarak ekliyoruz (Deep Copy)
        for (Route r : other.routes) {
            this.routes.add(new Route(r));
        }
    }

    public City getHub() { return hub; }
    public void setHub(City hub) { this.hub = hub; }
    public List<Route> getRoutes() { return routes; }

    // Bu depota ait rotaların toplam mesafesi
    public int calculateCost() {
        int totalCost = 0;
        for (Route r : routes) {
            totalCost += r.calculateCost(this.hub);
        }
        return totalCost;
    }
}