import java.util.List;

public class SwapNodesBetweenRoutes implements Move {
    @Override
    public boolean apply(Solution solution) {
        List<Depot> depots = solution.getDepots();

        // Sistemde toplam kaç rota olduğuna bakalım. En az 2 olmalı ki aralarında takas yapalım.
        int totalRoutes = 0;
        for (Depot d : depots) totalRoutes += d.getRoutes().size();
        if (totalRoutes < 2) return false;

        // 1. Rastgele Rota Seçimi
        Depot d1 = depots.get(RandomUtils.getRandomInt(depots.size()));
        Route r1 = d1.getRoutes().get(RandomUtils.getRandomInt(d1.getRoutes().size()));

        // 2. İlk rotadan "Farklı" İkinci Bir Rota Seçimi 
        Depot d2;
        Route r2;
        do {
            d2 = depots.get(RandomUtils.getRandomInt(depots.size()));
            r2 = d2.getRoutes().get(RandomUtils.getRandomInt(d2.getRoutes().size()));
        } while (r1 == r2);

        if (r1.getPath().isEmpty() || r2.getPath().isEmpty()) return false;

        // Rastgele iki indeks seç ve şehirleri takas et
        int n1 = RandomUtils.getRandomInt(r1.getPath().size());
        int n2 = RandomUtils.getRandomInt(r2.getPath().size());

        City c1 = r1.getPath().get(n1);
        City c2 = r2.getPath().get(n2);

        r1.getPath().set(n1, c2);
        r2.getPath().set(n2, c1);

        return true;
    }

    @Override
    public String getName() { return "swapNodesBetweenRoutes"; }
}