import java.util.ArrayList;
import java.util.List;

public class Solution {
    private List<Depot> depots;

    // Normal Constructor
    public Solution() {
        this.depots = new ArrayList<>();
    }

    // COPY CONSTRUCTOR (Rollback / Geri alma işlemi için hayati önem taşır)
    public Solution(Solution other) {
        this.depots = new ArrayList<>();
        // İçindeki her depotu KOPYA KURUCU ile klonlayarak ekliyoruz (Deep Copy)
        for (Depot d : other.depots) {
            this.depots.add(new Depot(d));
        }
    }

    public void addDepot(Depot depot) { this.depots.add(depot); }
    public List<Depot> getDepots() { return depots; }

    // Tüm sistemin (tüm rotaların) toplam maliyetini (metrik cinsinden) verir
    public int calculateTotalCost() {
        int totalCost = 0;
        for (Depot d : depots) {
            totalCost += d.calculateCost();
        }
        return totalCost;
    }
}